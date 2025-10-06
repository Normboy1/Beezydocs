import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { documentService } from '../services/documentService';
import './Dashboard.css';

function Dashboard() {
  const [documents, setDocuments] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showNewDocModal, setShowNewDocModal] = useState(false);
  const [newDocTitle, setNewDocTitle] = useState('');
  const [error, setError] = useState('');
  
  const navigate = useNavigate();

  useEffect(() => {
    loadDocuments();
  }, []);

  const loadDocuments = async () => {
    try {
      const docs = await documentService.getAllDocuments();
      setDocuments(docs);
    } catch (error) {
      console.error('Error loading documents:', error);
      setError('Failed to load documents');
    } finally {
      setLoading(false);
    }
  };

  const handleCreateDocument = async () => {
    if (!newDocTitle.trim()) {
      setError('Please enter a document title');
      return;
    }

    try {
      const newDoc = await documentService.createDocument(newDocTitle);
      setShowNewDocModal(false);
      setNewDocTitle('');
      navigate(`/document/${newDoc.id}`);
    } catch (error) {
      console.error('Error creating document:', error);
      setError('Failed to create document');
    }
  };

  const handleDeleteDocument = async (id, e) => {
    e.stopPropagation();
    
    if (window.confirm('Are you sure you want to delete this document?')) {
      try {
        await documentService.deleteDocument(id);
        loadDocuments();
      } catch (error) {
        console.error('Error deleting document:', error);
        setError('Failed to delete document');
      }
    }
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { 
      year: 'numeric', 
      month: 'short', 
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  return (
    <div className="dashboard">
      <header className="dashboard-header">
        <div className="header-left">
          <h1>📄 Google Docs Clone</h1>
        </div>
        <div className="header-right">
          <span className="user-info">Simple Document Editor</span>
        </div>
      </header>

      <div className="dashboard-content">
        <div className="dashboard-actions">
          <button 
            onClick={() => setShowNewDocModal(true)} 
            className="btn btn-primary btn-create"
          >
            + New Document
          </button>
        </div>

        {error && <div className="error-message">{error}</div>}

        {loading ? (
          <div className="loading">Loading documents...</div>
        ) : documents.length === 0 ? (
          <div className="empty-state">
            <h2>No documents yet</h2>
            <p>Create your first document to get started</p>
          </div>
        ) : (
          <div className="documents-grid">
            {documents.map((doc) => (
              <div 
                key={doc.id} 
                className="document-card"
                onClick={() => navigate(`/document/${doc.id}`)}
              >
                <div className="document-icon">📄</div>
                <div className="document-info">
                  <h3>{doc.title}</h3>
                  <p className="document-meta">
                    Owner: {doc.ownerUsername}
                  </p>
                  <p className="document-meta">
                    Updated: {formatDate(doc.updatedAt)}
                  </p>
                  {doc.isPublic && <span className="badge">Public</span>}
                </div>
                <button 
                  className="btn-delete"
                  onClick={(e) => handleDeleteDocument(doc.id, e)}
                >
                  🗑️
                </button>
              </div>
            ))}
          </div>
        )}
      </div>

      {showNewDocModal && (
        <div className="modal-overlay" onClick={() => setShowNewDocModal(false)}>
          <div className="modal" onClick={(e) => e.stopPropagation()}>
            <h2>Create New Document</h2>
            <div className="input-group">
              <label>Document Title</label>
              <input
                type="text"
                value={newDocTitle}
                onChange={(e) => setNewDocTitle(e.target.value)}
                placeholder="Enter document title"
                autoFocus
              />
            </div>
            <div className="modal-actions">
              <button 
                onClick={() => setShowNewDocModal(false)} 
                className="btn btn-secondary"
              >
                Cancel
              </button>
              <button 
                onClick={handleCreateDocument} 
                className="btn btn-primary"
              >
                Create
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

export default Dashboard;
