import React, { useState, useEffect, useRef } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import ReactQuill from 'react-quill';
import 'react-quill/dist/quill.snow.css';
import { documentService } from '../services/documentService';
import websocketService from '../services/websocketService';
import './Editor.css';

function Editor() {
  const { id } = useParams();
  const navigate = useNavigate();
  const user = { username: 'anonymous' };
  
  const [document, setDocument] = useState(null);
  const [content, setContent] = useState('');
  const [title, setTitle] = useState('');
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [activeUsers, setActiveUsers] = useState([]);
  const [isPublic, setIsPublic] = useState(false);
  
  const quillRef = useRef(null);
  const saveTimeoutRef = useRef(null);
  const isRemoteChange = useRef(false);

  useEffect(() => {
    loadDocument();
    
    return () => {
      websocketService.disconnect();
      if (saveTimeoutRef.current) {
        clearTimeout(saveTimeoutRef.current);
      }
    };
  }, [id]);

  useEffect(() => {
    if (document) {
      websocketService.connect(id, handleWebSocketMessage);
      
      // Announce user joined
      websocketService.sendMessage(id, {
        documentId: id,
        username: user.username,
        action: 'join'
      });
    }
  }, [document]);

  const loadDocument = async () => {
    try {
      const doc = await documentService.getDocument(id);
      setDocument(doc);
      setTitle(doc.title);
      setContent(doc.content || '');
      setIsPublic(doc.isPublic);
    } catch (error) {
      console.error('Error loading document:', error);
      alert('Failed to load document');
      navigate('/dashboard');
    } finally {
      setLoading(false);
    }
  };

  const handleWebSocketMessage = (message) => {
    if (message.username !== user.username) {
      if (message.action === 'update') {
        isRemoteChange.current = true;
        setContent(message.content);
      } else if (message.action === 'join') {
        setActiveUsers(prev => [...prev, message.username]);
      } else if (message.action === 'leave') {
        setActiveUsers(prev => prev.filter(u => u !== message.username));
      }
    }
  };

  const handleContentChange = (value) => {
    setContent(value);
    
    if (!isRemoteChange.current) {
      // Clear existing timeout
      if (saveTimeoutRef.current) {
        clearTimeout(saveTimeoutRef.current);
      }
      
      // Send update via WebSocket
      websocketService.sendMessage(id, {
        documentId: id,
        content: value,
        username: user.username,
        action: 'update'
      });
      
      // Auto-save after 2 seconds of no typing
      saveTimeoutRef.current = setTimeout(() => {
        saveDocument(value);
      }, 2000);
    } else {
      isRemoteChange.current = false;
    }
  };

  const saveDocument = async (contentToSave = content) => {
    setSaving(true);
    try {
      await documentService.updateDocument(id, title, contentToSave, isPublic);
    } catch (error) {
      console.error('Error saving document:', error);
    } finally {
      setSaving(false);
    }
  };

  const handleTitleChange = (e) => {
    setTitle(e.target.value);
    
    if (saveTimeoutRef.current) {
      clearTimeout(saveTimeoutRef.current);
    }
    
    saveTimeoutRef.current = setTimeout(() => {
      saveDocument();
    }, 1000);
  };

  const handleTogglePublic = async () => {
    const newPublicState = !isPublic;
    setIsPublic(newPublicState);
    await documentService.updateDocument(id, title, content, newPublicState);
  };

  const handleDownloadPdf = async () => {
    try {
      await documentService.downloadAsPdf(id, title);
    } catch (error) {
      console.error('Error downloading PDF:', error);
      alert('Failed to download PDF');
    }
  };

  const modules = {
    toolbar: [
      [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
      [{ 'font': [] }],
      [{ 'size': ['small', false, 'large', 'huge'] }],
      ['bold', 'italic', 'underline', 'strike'],
      [{ 'color': [] }, { 'background': [] }],
      [{ 'script': 'sub'}, { 'script': 'super' }],
      [{ 'list': 'ordered'}, { 'list': 'bullet' }],
      [{ 'indent': '-1'}, { 'indent': '+1' }],
      [{ 'align': [] }],
      ['blockquote', 'code-block'],
      ['link', 'image', 'video'],
      ['clean']
    ]
  };

  if (loading) {
    return <div className="loading">Loading document...</div>;
  }

  return (
    <div className="editor-container">
      <header className="editor-header">
        <div className="header-left">
          <button onClick={() => navigate('/dashboard')} className="btn-back">
            ← Back
          </button>
          <input
            type="text"
            value={title}
            onChange={handleTitleChange}
            className="title-input"
            placeholder="Untitled Document"
          />
          {saving && <span className="saving-indicator">Saving...</span>}
        </div>
        <div className="header-right">
          <button 
            onClick={handleDownloadPdf}
            className="btn btn-secondary"
            title="Download as PDF"
          >
            📄 PDF
          </button>
          {activeUsers.length > 0 && (
            <div className="active-users">
              <span>👥 {activeUsers.length} active</span>
            </div>
          )}
        </div>
      </header>

      <div className="editor-content">
        <ReactQuill
          ref={quillRef}
          theme="snow"
          value={content}
          onChange={handleContentChange}
          modules={modules}
          placeholder="Start typing..."
        />
      </div>
    </div>
  );
}

export default Editor;
