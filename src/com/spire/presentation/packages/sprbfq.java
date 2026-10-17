package com.spire.presentation.packages;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

public final class sprbfq {
   public final sproga spr_u00AE_;
   public final Proxy spr_u00A9_;
   public final sprhyp spr_u2019_;
   public final sprehq spr_u00B6_;
   public final SSLSocketFactory spr_u201C_;
   public final List<sprdaq> spr_u2018_;
   public final List<sprtfq> spr_u2020_;
   public final sprzda spr_u2026_;
   public final ProxySelector spr_u203C_;
   public final HostnameVerifier spr_u201D_;
   public final SocketFactory spr_u2031_;

   @Deprecated
   public String spr_u252A__u2532_/* $VF was: spr┪┲ */() {
      return this.spr_u00B6_.spr_u00A7__u2533_/* $VF was: spr§┳ */();
   }

   public List<sprdaq> spr_u2019__u2533_/* $VF was: spr’┳ */() {
      return this.spr_u2018_;
   }

   public sprhyp spr_u2584__u2533_/* $VF was: spr▄┳ */() {
      return this.spr_u2019_;
   }

   public List<sprtfq> spr_u252C__u2533_/* $VF was: spr┬┳ */() {
      return this.spr_u2020_;
   }

   public SocketFactory spr_u322E__u20DE__u2534_/* $VF was: spr㈮⃞┴ */() {
      return this.spr_u2031_;
   }

   public SSLSocketFactory spr_u201D__u2533_/* $VF was: spr”┳ */() {
      return this.spr_u201C_;
   }

   @Deprecated
   public int spr_u2500__u2532_/* $VF was: spr─┲ */() {
      return this.spr_u00B6_.spr_u2541__u2534_/* $VF was: spr╁┴ */();
   }

   public sprbfq(
      String s,
      int i,
      sprzda sprzda,
      SocketFactory socketfactory,
      SSLSocketFactory sslsocketfactory,
      HostnameVerifier hostnameverifier,
      sprhyp sprhyp,
      sproga sproga,
      Proxy proxy,
      List<sprdaq> list,
      List<sprtfq> list1,
      ProxySelector proxyselector
   ) {
      this.spr_u00B6_ = new sprzbq()
         .spr_u00B6__u2533_/* $VF was: spr¶┳ */(sslsocketfactory != null ? "https" : "http")
         .spr_u2545__u2534_/* $VF was: spr╅┴ */(s)
         .spr_u2547__u2533_/* $VF was: spr╇┳ */(i)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      if (sprzda == null) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ws`=. 3sfq\u007f"));
      }

      this.spr_u2026_ = sprzda;
      if (socketfactory == null) {
         throw new IllegalArgumentException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017l\u0007h\u0001w\"b\u0007w\u000bq\u001d#Y>Dm\u0011o\b"));
      }

      this.spr_u2031_ = socketfactory;
      if (sproga == null) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("rhguvsgtp|gra=. 3sfq\u007f"));
      }

      this.spr_u00AE_ = sproga;
      if (list == null) {
         throw new IllegalArgumentException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014q\u000bw\u000b`\u000bo\u0017#Y>Dm\u0011o\b"));
      }

      this.spr_u2018_ = sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list);
      if (list1 == null) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("pr}sv~gt|s@mv~`=. 3sfq\u007f"));
      }

      this.spr_u2020_ = sprtpp.spr_u2449__u2534_/* $VF was: spr⑉┴ */(list1);
      if (proxyselector == null) {
         throw new IllegalArgumentException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014q\u000b{\u001dP\u0001o\u0001`\u0010l\u0016#Y>Dm\u0011o\b"));
      }

      this.spr_u203C_ = proxyselector;
      this.spr_u00A9_ = proxy;
      this.spr_u201C_ = sslsocketfactory;
      this.spr_u201D_ = hostnameverifier;
      this.spr_u2019_ = sprhyp;
   }

   @Override
   public int hashCode() {
      int i = 17;
      i = 31 * i + this.spr_u00B6_.hashCode();
      i = 31 * i + this.spr_u2026_.hashCode();
      i = 31 * i + this.spr_u00AE_.hashCode();
      i = 31 * i + this.spr_u2018_.hashCode();
      i = 31 * i + this.spr_u2020_.hashCode();
      i = 31 * i + this.spr_u203C_.hashCode();
      i = 31 * i + (this.spr_u00A9_ != null ? this.spr_u00A9_.hashCode() : 0);
      i = 31 * i + (this.spr_u201C_ != null ? this.spr_u201C_.hashCode() : 0);
      i = 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
      return 31 * i + (this.spr_u2019_ != null ? this.spr_u2019_.hashCode() : 0);
   }

   public sprzda spr_u2555__u2534_/* $VF was: spr╕┴ */() {
      return this.spr_u2026_;
   }

   public HostnameVerifier spr_u2522__u2533_/* $VF was: spr┢┳ */() {
      return this.spr_u201D_;
   }

   public sprehq spr_u2589__u2533_/* $VF was: spr▉┳ */() {
      return this.spr_u00B6_;
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprbfq) {
         sprbfq sprbfq = (sprbfq)object;
         return this.spr_u00B6_.equals(sprbfq.spr_u00B6_)
            && this.spr_u2026_.equals(sprbfq.spr_u2026_)
            && this.spr_u00AE_.equals(sprbfq.spr_u00AE_)
            && this.spr_u2018_.equals(sprbfq.spr_u2018_)
            && this.spr_u2020_.equals(sprbfq.spr_u2020_)
            && this.spr_u203C_.equals(sprbfq.spr_u203C_)
            && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u00A9_, sprbfq.spr_u00A9_)
            && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u201C_, sprbfq.spr_u201C_)
            && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u201D_, sprbfq.spr_u201D_)
            && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u2019_, sprbfq.spr_u2019_);
      } else {
         return false;
      }
   }

   public Proxy spr_u2533__u2535_/* $VF was: spr┳┵ */() {
      return this.spr_u00A9_;
   }

   public ProxySelector spr_u257E__u2534_/* $VF was: spr╾┴ */() {
      return this.spr_u203C_;
   }

   public sproga spr_u2557__u2534_/* $VF was: spr╗┴ */() {
      return this.spr_u00AE_;
   }
}
