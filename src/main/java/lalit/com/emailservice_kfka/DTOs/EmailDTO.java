package lalit.com.emailservice_kfka.DTOs;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailDTO {
    private String to;
    private String subject;
    private String body;
    private String from;
    private String cc;
    private String bcc;

}
