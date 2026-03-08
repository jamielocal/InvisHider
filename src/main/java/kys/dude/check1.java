package kys.dude;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

import org.bukkit.event.Listener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

public class check1 implements Listener{
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player vic = e.getEntity();
        Player kil = vic.getKiller();
        if (kil != null) {
            if (kil.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
                String msg = ChatColor.WHITE + vic.getName() + " Has Been Killed.";
                e.setDeathMessage(msg); 

            }
            
        }
    }
}