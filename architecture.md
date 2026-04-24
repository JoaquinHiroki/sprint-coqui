# Arquitectura del Sistema — Kafka Microservicios

```
[ React App 1 :5173 ] -----> [ Spring Boot Producer :8000 ] -----> [ Kafka :29092 ]
                                                                           |
[ React App 2 :5174 ] -----> [ Spring Boot Producer :8000 ] -------------|
                                                                           |
                                                              [ Spring Boot Consumer :8100 ]
                                                                           |
                                                              [ MySQL :3308 ]


[ Python Consumer ]  <-----  [ Kafka :29092 ]
```
