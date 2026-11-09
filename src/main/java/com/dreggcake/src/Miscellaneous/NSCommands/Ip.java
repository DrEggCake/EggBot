package com.dreggcake.src.Miscellaneous.NSCommands;

import com.dreggcake.src.Config.Config;
import com.dreggcake.src.Utility.Channels;
import com.dreggcake.src.Utility.ServerIpProvider;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.Color;
import java.util.List;

public class Ip extends ListenerAdapter {

    private final ServerIpProvider ipProvider;

    public Ip(ServerIpProvider ipProvider) {
        this.ipProvider = ipProvider;
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getMessage().getCategory() == Channels.TICKET_CATEGORY)
            return;
        String msg = event.getMessage().getContentRaw();
        if (msg.equalsIgnoreCase("!ip") || msg.equalsIgnoreCase("ip?")) {
            sendIp(event.getMessage(), event);
        }
    }

    private void sendIp(Message message, MessageReceivedEvent event) {
        EmbedBuilder embed = new EmbedBuilder();
        embed.setTitle(":video_game: Server IP");
        embed.setDescription(buildDescription());
        embed.setColor(Color.BLUE);
        embed.setFooter(Config.getString("messages.footerText", "Your Server") + " | Auto Response",
                event.getJDA().getSelfUser().getEffectiveAvatarUrl());

        message.replyEmbeds(embed.build()).queue();
    }

    private String buildDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(ipSection(":desktop:", "Java", ipProvider.javaIps())).append("\n");
        sb.append(ipSection(":mobile_phone:", "Bedrock", ipProvider.bedrockIps())).append("\n");
        sb.append("Port: __**").append(ipProvider.port()).append("**__");
        return sb.toString();
    }

    private String ipSection(String emoji, String label, List<String> ips) {
        StringBuilder sb = new StringBuilder();
        sb.append(emoji).append(" **").append(label).append(":**\n");
        if (ips == null || ips.isEmpty()) {
            sb.append("Not configured");
        } else {
            for (String ip : ips) {
                sb.append("• `").append(ip).append("`\n");
            }
        }
        return sb.toString();
    }
}
