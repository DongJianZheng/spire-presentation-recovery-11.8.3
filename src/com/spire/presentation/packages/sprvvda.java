package com.spire.presentation.packages;

public final class sprvvda extends sprisq implements sproq {
   private boolean spr_u2031_;

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s) != -1;
   }

   public boolean spr_u2121__u215C_/* $VF was: spr℡⅜ */(sprplda sprplda) {
      return this.spr_u224B__u215D_/* $VF was: spr≋⅝ */(sprplda) != -1;
   }

   public void spr_u2120__u215C_/* $VF was: spr℠⅜ */(sprvvda sprvvda) {
      if (sprvvda == null) {
         throw new sprkyja(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017I\u0018J\u0011E\u0000O\u001bH"));
      }

      if (this.spr_u2031_) {
         throw new sprmmia(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("V&g;}-z1}-3?a;3,v?w~|0\u007f'"));
      }

      int i;
      for (int j = i = 0; j < sprvvda.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = i) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvvda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i++));
      }
   }

   public int spr_u2586__u2521_/* $VF was: spr▆┡ */(String s) {
      if (s == null) {
         throw new sprkyja(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001dB"));
      }

      int i;
      for (int j = i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = ++i) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(((sprplda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u232B__u2013_/* $VF was: spr⌫– */(), s)) {
            return i;
         }
      }

      return -1;
   }

   public sprvvda(sprosda sprosda) {
      this();
      this.spr_u2031_ = true;
      if (sprosda != null) {
         if (sprosda.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48) {
            throw new sprcqq(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017}(r2z:3;k*v0`7|0`~u1a3r*"));
         }

         int i;
         for (int j = i = 0; j < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
            sprplda sprplda = new sprplda(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
            i++;
            this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprplda);
         }
      }
   }

   public sprplda spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (sprplda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public int spr_u224B__u215D_/* $VF was: spr≋⅝ */(sprplda sprplda) {
      if (sprplda == null) {
         throw new sprkyja("extension");
      }

      int i;
      for (int j = i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = ++i) {
         if (((sprplda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).equals(sprplda)) {
            return i;
         }
      }

      return -1;
   }

   public void spr_u2042__u215D_/* $VF was: spr⁂⅝ */(int i, sprplda sprplda) {
      if (sprplda == null) {
         throw new sprkyja("extension");
      }

      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprplda);
   }

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      if (s == null) {
         throw new sprkyja(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u001dB"));
      }

      int i;
      if ((i = this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s)) != -1) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().removeAt(i);
      }
   }

   public void spr_u215F__u215D_/* $VF was: spr⅟⅝ */(sprplda[] asprplda, int i) {
      if (asprplda == null) {
         throw new sprkyja(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("v&g;}-z1}-"));
      }

      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprplda), i);
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      if (this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size() < 1) {
         return null;
      }

      sprosda sprosda = new sprosda((byte)48);

      int i;
      for (int j = i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = i) {
         sprplda sprplda = (sprplda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         sprosda.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprplda.spr_u2026__u215E_/* $VF was: spr…⅞ */());
      }

      return sprosda.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public int spr_u2109__u215C_/* $VF was: spr℉⅜ */(sprplda sprplda) {
      if (sprplda == null) {
         throw new sprkyja("extension");
      } else if (this.spr_u2031_) {
         throw new sprmmia(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("1^\u0000C\u001aU\u001dI\u001aUTG\u0006CTT\u0011G\u0010\u0006\u001bH\u0018_"));
      } else {
         return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprplda);
      }
   }

   public void spr_u215A__u215C_/* $VF was: spr⅚⅜ */(sprplda[] asprplda) {
      if (asprplda == null) {
         throw new sprkyja("extension");
      }

      if (this.spr_u2031_) {
         throw new sprmmia(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("V&g;}-z1}-3?a;3,v?w~|0\u007f'"));
      }

      int i;
      for (int j = i = 0; j < asprplda.length; j = i) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(asprplda[i++]);
      }
   }

   public void spr_u00A9__u215E_/* $VF was: spr©⅞ */(sprplda sprplda) {
      if (sprplda == null) {
         throw new sprkyja("extension");
      }

      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprplda);
   }

   @sprtea
   @Override
   public sprtca iterator() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().iterator();
   }

   public sprplda spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      int i;
      return (i = this.spr_u2586__u2521_/* $VF was: spr▆┡ */(s)) == -1 ? null : (sprplda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public sprvvda() {
   }
}
