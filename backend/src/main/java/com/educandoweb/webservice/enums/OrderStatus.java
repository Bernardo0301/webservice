package com.educandoweb.webservice.enums;


public enum OrderStatus {

    
    WAITING_PAYMENT("WAITING_PAYMENT"),
    PAID("PAID"),
    SHIPPED("SHIPPED"),
    DELIVERED("DELIVERED"),
    CANCELED("CANCELED");

    private final String status;

        private OrderStatus(String status){
            this.status = status;
        }

        public String getStatus(){
            return status;
        }

        public static OrderStatus valueOfStatus(String status){
            for (OrderStatus value : OrderStatus.values()){
                if (value.getStatus().equalsIgnoreCase(status)){
                    return value;
                }
            }

            throw new IllegalArgumentException("Invalid Order Status");
            
        }

}
