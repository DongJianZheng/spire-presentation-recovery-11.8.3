package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbmia;
import com.spire.presentation.packages.sprecq;
import com.spire.presentation.packages.sprehq;
import com.spire.presentation.packages.sprkaq;
import com.spire.presentation.packages.sprngq;
import com.spire.presentation.packages.sproga;
import com.spire.presentation.packages.sprriq;
import com.spire.presentation.packages.sprxno;
import java.net.InetAddress;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Authenticator.RequestorType;
import java.util.List;

public final class sprrqp implements sproga {
   public static final sproga spr_u2031_ = new sprrqp();

   @Override
   public sprecq spr_u2030__u00AE_/* $VF was: spr‰® */(Proxy proxy, sprkaq sprkaq) throws IOException {
      List list = sprkaq.spr_u215F__u2534_/* $VF was: spr⅟┴ */();
      sprecq sprecq;
      sprehq sprehq = (sprecq = sprkaq.spr_u2120__u00AE_/* $VF was: spr℠® */()).spr_u258C__u2533_/* $VF was: spr▌┳ */();
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprriq sprriq = (sprriq)list.get(i);
         PasswordAuthentication passwordauthentication;
         if (sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#O\u0012G\u0002").equalsIgnoreCase(sprriq.spr_u222C__u2533_/* $VF was: spr∬┳ */())
            && (
                  passwordauthentication = Authenticator.requestPasswordAuthentication(
                     sprehq.spr_u00A7__u2533_/* $VF was: spr§┳ */(),
                     this.spr_u21C7__u2536_/* $VF was: spr⇇┶ */(proxy, sprehq),
                     sprehq.spr_u2541__u2534_/* $VF was: spr╁┴ */(),
                     sprehq.spr_u25A9__u2534_/* $VF was: spr▩┴ */(),
                     sprriq.spr_u258A__u2533_/* $VF was: spr▊┳ */(),
                     sprriq.spr_u222C__u2533_/* $VF was: spr∬┳ */(),
                     sprehq.spr_u2589__u2533_/* $VF was: spr▉┳ */(),
                     RequestorType.SERVER
                  )
               )
               != null) {
            String s = sprngq.spr_u2594__u2534_/* $VF was: spr▔┴ */(passwordauthentication.getUserName(), new String(passwordauthentication.getPassword()));
            return sprecq.spr_u2444__u2533_/* $VF was: spr⑄┳ */()
               .spr_u2500__u2534_/* $VF was: spr─┴ */(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("+R\u001eO\u0005U\u0003]\u000bS\u0003H\u0004"), s)
               .spr_u2535__u2013_/* $VF was: spr┵– */();
         }
      }

      return null;
   }

   @Override
   public sprecq spr_u2501__u00AE_/* $VF was: spr━® */(Proxy proxy, sprkaq sprkaq) throws IOException {
      List list = sprkaq.spr_u215F__u2534_/* $VF was: spr⅟┴ */();
      sprecq sprecq;
      sprehq sprehq = (sprecq = sprkaq.spr_u2120__u00AE_/* $VF was: spr℠® */()).spr_u258C__u2533_/* $VF was: spr▌┳ */();
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprriq sprriq = (sprriq)list.get(i);
         InetSocketAddress inetsocketaddress;
         PasswordAuthentication passwordauthentication;
         if (sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#O\u0012G\u0002").equalsIgnoreCase(sprriq.spr_u222C__u2533_/* $VF was: spr∬┳ */())
            && (
                  passwordauthentication = Authenticator.requestPasswordAuthentication(
                     (inetsocketaddress = (InetSocketAddress)proxy.address()).getHostName(),
                     this.spr_u21C7__u2536_/* $VF was: spr⇇┶ */(proxy, sprehq),
                     inetsocketaddress.getPort(),
                     sprehq.spr_u25A9__u2534_/* $VF was: spr▩┴ */(),
                     sprriq.spr_u258A__u2533_/* $VF was: spr▊┳ */(),
                     sprriq.spr_u222C__u2533_/* $VF was: spr∬┳ */(),
                     sprehq.spr_u2589__u2533_/* $VF was: spr▉┳ */(),
                     RequestorType.PROXY
                  )
               )
               != null) {
            String s = sprngq.spr_u2594__u2534_/* $VF was: spr▔┴ */(passwordauthentication.getUserName(), new String(passwordauthentication.getPassword()));
            return sprecq.spr_u2444__u2533_/* $VF was: spr⑄┳ */()
               .spr_u2500__u2534_/* $VF was: spr─┴ */(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */(":U\u0005_\u0013\n+R\u001eO\u0005U\u0003]\u000bS\u0003H\u0004"), s)
               .spr_u2535__u2013_/* $VF was: spr┵– */();
         }
      }

      return null;
   }

   private /* synthetic */ InetAddress spr_u21C7__u2536_(Proxy arg0, sprehq arg1) throws IOException {
        if (arg0 != null && arg0.type() != Proxy.Type.DIRECT) {
            return ((InetSocketAddress)arg0.address()).getAddress();
        }
        return InetAddress.getByName(arg1.spr_u00A7__u2533_());
    }
}
