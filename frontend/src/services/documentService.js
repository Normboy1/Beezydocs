import axios from 'axios';

const API_URL = 'http://localhost:8080/api/documents';

export const documentService = {
  getAllDocuments: async () => {
    const response = await axios.get(API_URL);
    return response.data;
  },

  getDocument: async (id) => {
    const response = await axios.get(`${API_URL}/${id}`);
    return response.data;
  },

  createDocument: async (title, content = '', isPublic = false) => {
    const response = await axios.post(API_URL, {
      title,
      content,
      isPublic
    });
    return response.data;
  },

  updateDocument: async (id, title, content, isPublic) => {
    const response = await axios.put(`${API_URL}/${id}`, {
      title,
      content,
      isPublic
    });
    return response.data;
  },

  deleteDocument: async (id) => {
    const response = await axios.delete(`${API_URL}/${id}`);
    return response.data;
  },

  addCollaborator: async (documentId, username) => {
    const response = await axios.post(`${API_URL}/${documentId}/collaborators`, {
      username
    });
    return response.data;
  },

  downloadAsPdf: async (documentId, title) => {
    const response = await axios.get(`${API_URL}/${documentId}/download/pdf`, {
      responseType: 'blob'
    });
    
    // Create download link
    const url = window.URL.createObjectURL(new Blob([response.data]));
    const link = document.createElement('a');
    link.href = url;
    link.setAttribute('download', `${title || 'document'}.pdf`);
    document.body.appendChild(link);
    link.click();
    link.remove();
    window.URL.revokeObjectURL(url);
  }
};
