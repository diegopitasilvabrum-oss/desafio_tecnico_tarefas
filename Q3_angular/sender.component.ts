
import { Component } from '@angular/core';
import { MensagemService } from './mensagem.service';

@Component({
  selector: 'app-sender',
  template: `
    <input [(ngModel)]="texto" placeholder="Digite a mensagem" />
    <button (click)="enviar()">Enviar</button>
  `
})
export class SenderComponent {
  texto = '';
  constructor(private svc: MensagemService) {}
  enviar() { this.svc.mudarMensagem(this.texto); }
}
