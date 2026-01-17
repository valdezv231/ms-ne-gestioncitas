package com.example.msnegestioncitas.service;

import com.example.msnegestioncitas.entity.Cita;
import com.example.msnegestioncitas.repository.CitaRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.kafka.topic.citas}")
    private String topicName;

    public Cita crearCita(Cita cita) {
        Cita nuevaCita = citaRepository.save(cita);

        String cuerpoCorreo = String.format(
                "Hola, se ha agendado una cita para tu mascota '%s' el día %s. Motivo: %s",
                nuevaCita.getNombreMascota(),
                nuevaCita.getFechaCita().toString(),
                nuevaCita.getMotivo()
        );
        String json = new JSONObject()
                .put("mensaje", cuerpoCorreo)
                .toString();
        kafkaTemplate.send(topicName, nuevaCita.getEmailDueno(), json);
        return nuevaCita;
    }
}

