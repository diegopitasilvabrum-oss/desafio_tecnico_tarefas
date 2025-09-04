
import { Component } from '@angular/core';
import { MensagemService } from './mensagem.service';

@Component({
  selector: 'app-receiver',
  template: `<p>Mensagem atual: {{ msg }}</p>`
})
export class ReceiverComponent {
  msg = '';
  constructor(private svc: MensagemService) {
    this.svc.mensagemAtual.subscribe(v => this.msg = v);
  }
}
