package es.fplumara.dam1.actividades.discord;

import es.fplumara.dam1.actividades.service.EmailService;
import es.fplumara.dam1.actividades.service.impl.EmailServiceImpl;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class DiscordCommands extends ListenerAdapter {

    // Servicio de email (reutilizamos el que ya existe)
    private final EmailService emailService = new EmailServiceImpl();

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {

        switch (event.getName()) {

            case "ping":
                event.reply("pong! ").queue();
                break;

            case "hora":
                try {
                    String zone = event.getOption("zone").getAsString();

                    Date date = new Date();
                    DateFormat df = new SimpleDateFormat("HH:mm:ss");
                    df.setTimeZone(TimeZone.getTimeZone(zone));

                    String horaFormateada = df.format(date);
                    event.reply("Hora en **" + zone + "**: " + horaFormateada).queue();

                } catch (Exception e) {
                    event.reply("Zona horaria inválida").queue();
                }
                break;

            case "email":
                try {
                    String to = event.getOption("to").getAsString();
                    String subject = event.getOption("subject").getAsString();
                    String body = event.getOption("body").getAsString();

                    emailService.sendEmail(to, subject, body);

                    event.reply(" Email enviado correctamente a " + to).queue();

                } catch (Exception e) {
                    event.reply(" Error enviando el email: " + e.getMessage()).queue();
                }
                break;

            default:
                event.reply("Comando no reconocido").queue();
        }
    }
}








//Going to use ZOHO