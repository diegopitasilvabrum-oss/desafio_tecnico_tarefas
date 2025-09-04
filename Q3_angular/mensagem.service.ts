
import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class MensagemService {
  private mensagem$ = new BehaviorSubject<string>('Olá');
  mensagemAtual = this.mensagem$.asObservable();

  mudarMensagem(msg: string) {
    this.mensagem$.next(msg);
  }
}
