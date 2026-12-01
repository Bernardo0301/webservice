//Contrato de Pedidos

import type { User } from "./user";

//Status do pedido
export type OrderStatus = 'WAITING_PAYMENT' | 'PAID' | 'SHIPPED' | 'DELIVERED' | 'CANCELED';

//Contrato Principal -> Dados Ordem API

export interface Order{
    id: number;
    moment: string; //instant
    client: User;
    orderStatus: OrderStatus;
    createdAt: string;
    updatedAt: string;
    total?: number; 
}

//Criar Ordem
export interface CreateOrderDTO {
  client: { id: number };
  orderStatus?: OrderStatus;
}

//Atualizar dados da Ordem (Parcial, ID fixo)
export type UpdateOrderDTO =  Partial<Omit<Order, 'id' | 'createdAt' | 'updatedAt'>>;
