package com.spire.presentation.packages;

import java.io.IOException;

public class sprnpe extends sprvva {
   public static final sprnpe spr_u2020_ = new sprnpe(true);
   private static final byte[] spr_u2026_;
   private static final byte[] spr_u203C_;
   public static final sprnpe spr_u201D_ = new sprnpe(false);
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_[0];
   }

   /** @deprecated */
   public sprnpe(boolean i) {
      this.spr_u2031_ = i ? spr_u2026_ : spr_u203C_;
   }

   static {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = -1;
      spr_u2026_ = abyte;
      abyte = new byte[1];
      flag = true;
      abyte[0] = 0;
      spr_u203C_ = abyte;
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 3;
   }

   public static sprnpe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprnpe) ? spr_u224B__u201D_/* $VF was: spr≋” */(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(1, this.spr_u2031_);
   }

   public static sprnpe spr_u25A0__u21C6_/* $VF was: spr■⇆ */(boolean i) {
      return i ? spr_u2020_ : spr_u201D_;
   }

   public static sprnpe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprnpe) {
         return (sprnpe)object;
      }

      if (object instanceof byte[]) {
         byte[] abyte = (byte[])object;

         try {
            return (sprnpe)spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0017C\u0018N\u0014FQV\u001e\u0002\u0012M\u001fQ\u0005P\u0004A\u0005\u0002\u0013M\u001eN\u0014C\u001f\u0002\u0017P\u001eOQ@\bV\u0014y,\u0018Q"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u000e\b\u000b\u0001\u0000\u0005\u000bD\b\u0006\r\u0001\u0004\u0010G\r\tD\u0000\u0001\u0013-\t\u0017\u0013\u0005\t\u0007\u0002^G"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static sprnpe spr_u2154__u21C6_/* $VF was: spr⅔⇆ */(int i) {
      return i != 0 ? spr_u2020_ : spr_u201D_;
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public sprnpe(byte[] abyte) {
      if (abyte.length != 1) {
         throw new IllegalArgumentException(
            sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013[\u0005GQT\u0010N\u0004GQQ\u0019M\u0004N\u0015\u0002\u0019C\u0007GQ\u0013Q@\bV\u0014\u0002\u0018LQK\u0005")
         );
      }

      if (abyte[0] == 0) {
         this.spr_u2031_ = spr_u203C_;
      } else if ((abyte[0] & 255) == 255) {
         this.spr_u2031_ = spr_u2026_;
      } else {
         this.spr_u2031_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }
   }

   @Override
   public String toString() {
      return this.spr_u2031_[0] != 0 ? sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("051\"") : sprngk.spr_u2156__u201C_/* $VF was: spr⅖“ */("7c=q4");
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return sprvva instanceof sprnpe ? this.spr_u2031_[0] == ((sprnpe)sprvva).spr_u2031_[0] : false;
   }

   public static sprnpe spr_u224B__u201D_/* $VF was: spr≋” */(byte[] abyte) {
      if (abyte.length != 1) {
         throw new IllegalArgumentException(
            sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "&(++!&*G\u0012\u0006\b\u0012\u0001G\u0017\u000f\u000b\u0012\b\u0003D\u000f\u0005\u0011\u0001GUG\u0006\u001e\u0010\u0002D\u000e\nG\r\u0013"
            )
         );
      } else if (abyte[0] == 0) {
         return spr_u201D_;
      } else {
         return (abyte[0] & 255) == 255 ? spr_u2020_ : new sprnpe(abyte);
      }
   }

   public boolean spr_u2527__u222B_/* $VF was: spr┧∫ */() {
      return this.spr_u2031_[0] != 0;
   }
}
