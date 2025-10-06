import SockJS from 'sockjs-client';
import { Client } from '@stomp/stompjs';

class WebSocketService {
  constructor() {
    this.stompClient = null;
    this.connected = false;
  }

  connect(documentId, onMessageReceived) {
    this.stompClient = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
      onConnect: (frame) => {
        console.log('Connected: ' + frame);
        this.connected = true;
        
        this.stompClient.subscribe(`/topic/document/${documentId}`, (message) => {
          if (onMessageReceived) {
            onMessageReceived(JSON.parse(message.body));
          }
        });
      },
      onStompError: (error) => {
        console.error('WebSocket connection error:', error);
        this.connected = false;
      }
    });
    
    this.stompClient.activate();
  }

  sendMessage(documentId, message) {
    if (this.stompClient && this.connected) {
      this.stompClient.publish({
        destination: `/app/document/${documentId}`,
        body: JSON.stringify(message)
      });
    }
  }

  disconnect() {
    if (this.stompClient) {
      this.stompClient.deactivate();
      this.connected = false;
    }
  }
}

export default new WebSocketService();
