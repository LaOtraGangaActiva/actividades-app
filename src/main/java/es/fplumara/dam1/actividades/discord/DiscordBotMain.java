package es.fplumara.dam1.actividades.discord;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.interactions.commands.OptionType;

public class DiscordBotMain {

    // Pon aquí el ID del servidor de pruebas (Guild ID)
    private static final String GUILD_ID = "1468562039793385636";

    public static void main(String[] args) throws Exception {

        // Token del bot desde variable de entorno
        String token = System.getenv("DISCORD_TOKEN");
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Falta DISCORD_TOKEN en variables de entorno");
        }

        // Arranque del bot
        JDA jda = JDABuilder.createDefault(token)
                .addEventListeners(new DiscordCommands())
                .build()
                .awaitReady();

        // Registro de comandos slash
        var guild = jda.getGuildById(GUILD_ID);
        if (guild == null) {

            throw new IllegalStateException("No encuentro el guild con id " + GUILD_ID);
        }

        guild.upsertCommand("ping","Pasa la bola!").queue();
        guild.upsertCommand("hora","Devuelve la hora") .addOption(OptionType.STRING, "zone", "Lugar del mundo").queue();

        // /hora zone:<string>
        guild.upsertCommand("hora", "Dime la hora")
                .addOption(OptionType.STRING, "zone", "Zona horaria (UTC, Europe/Madrid, etc)", true)
                .queue();

        // /email to subject body
        guild.upsertCommand("email", "Enviar un email")
                .addOption(OptionType.STRING, "to", "Correo destino", true)
                .addOption(OptionType.STRING, "subject", "Asunto", true)
                .addOption(OptionType.STRING, "body", "Contenido del email", true)
                .queue();
    }
}
