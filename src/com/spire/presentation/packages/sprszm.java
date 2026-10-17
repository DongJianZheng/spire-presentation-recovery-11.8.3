package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

public abstract class sprszm extends sprxgf implements sprse<sprco> {
   public static final sprqbn spr_u201D_ = new spricn(sprszm.class, 16);
   public sprco[] spr_u2031_;

   public sprco[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      return sprrvm.spr_u2586__u2502_/* $VF was: spr▆│ */(this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      int i;
      int j = (i = this.spr_u2031_.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ this.spr_u2031_[i].spr_u201C_/* $VF was: spr“ */().hashCode();
      }

      return j;
   }

   public sprszm() {
      this.spr_u2031_ = sprrvm.spr_u203C_;
   }

   @Override
   public String toString() {
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      if (0 == i) {
         return "[]";
      }

      StringBuffer stringbuffer;
      StringBuffer stringbuffer1 = stringbuffer = new StringBuffer();
      stringbuffer1.append('[');
      int j = 0;

      while (true) {
         stringbuffer1.append(this.spr_u2031_[j++]);
         if (j >= i) {
            stringbuffer.append(']');
            return stringbuffer.toString();
         }

         stringbuffer1 = stringbuffer;
         stringbuffer.append(sprfar.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002G"));
      }
   }

   public abstract spridn spr_u2023__u2503_/* $VF was: spr‣┃ */();

   public sproug[] spr_u2042__u2503_/* $VF was: spr⁂┃ */() {
      int i;
      sproug[] asproug1 = new sproug[i = this.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sproug[] asproug = asproug1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sproug sproug = com.spire.presentation.packages.sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_[j]);
         j++;
         asproug[l] = sproug;
      }

      return asproug;
   }

   public static sprszm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprszm)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public sprszm(sprco sprco) {
      if (null == sprco) {
         throw new NullPointerException(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c,W,V,U=\u001ciX(U'T=\u001b+^iU<W%"));
      }

      sprco[] asprco = new sprco[1];
      boolean flag = true;
      asprco[0] = sprco;
      this.spr_u2031_ = asprco;
   }

   public sprszm(sprco[] asprco) {
      if (sproze.spr_u232C__u222D_/* $VF was: spr⌬∭ */(asprco)) {
         throw new NullPointerException(
            sprfar.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u0002B\u0002C\u0002@\u0013]@\u000e\u0004O\t@\bZGL\u0002\u000e\t[\u000bBK\u000e\b\\GM\b@\u0013O\u000e@G@\u0012B\u000b"
            )
         );
      }

      this.spr_u2031_ = sprrvm.spr_u2586__u2502_/* $VF was: spr▆│ */(asprco);
   }

   public abstract sprgzm spr_uFE34__u2502_/* $VF was: spr︴│ */();

   public Enumeration spr_u2532__u222B_/* $VF was: spr┲∫ */() {
      return new sprgan(this);
   }

   public sprco spr_u2026__u222B_/* $VF was: spr…∫ */(int i) {
      return this.spr_u2031_[i];
   }

   public sprqp spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      return new sprqym(this, i);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprfdn(this.spr_u2031_, false);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprcen(this.spr_u2031_, false);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length;
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return true;
   }

   public sprco[] spr_u3181__u2501_/* $VF was: sprㆁ━ */() {
      return this.spr_u2031_;
   }

   public abstract sproug spr_u2595__u2501_/* $VF was: spr▕━ */();

   public sprszm(sprrvm sprrvm) {
      if (null == sprrvm) {
         throw new NullPointerException(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c,W,V,U=m,X=T;\u001ciX(U'T=\u001b+^iU<W%"));
      }

      this.spr_u2031_ = sprrvm.spr_u2122__u2503_/* $VF was: spr™┃ */();
   }

   public sprszm(sprco[] asprco, boolean i) {
      this.spr_u2031_ = i ? sprrvm.spr_u2586__u2502_/* $VF was: spr▆│ */(asprco) : asprco;
   }

   public static sprszm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprszm)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprszm) {
               return (sprszm)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (sprszm)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprfar.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "H\u0006G\u000bK\u0003\u000e\u0013AGM\b@\u0014Z\u0015[\u0004ZG]\u0002_\u0012K\tM\u0002\u000e\u0001\\\bCGL\u001eZ\u0002u:\u0014G"
                        )
                     )
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<U\"U&L'\u001b&Y#^*OiR'\u001b.^=r'H=Z'X,\u0001i"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprszm)object;
      }
   }

   public sprgbf[] spr_u3181__u2502_/* $VF was: sprㆁ│ */() {
      int i;
      sprgbf[] asprgbf1 = new sprgbf[i = this.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprgbf[] asprgbf = asprgbf1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprgbf sprgbf = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_[j]);
         j++;
         asprgbf[l] = sprgbf;
      }

      return asprgbf;
   }

   @Override
   public Iterator<sprco> iterator() {
      return new sprief<>(this.spr_u2031_);
   }

   public abstract sprgbf spr_u00A7__u2502_/* $VF was: spr§│ */();

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprszm)) {
         return false;
      }

      sprszm sprszmx;
      sprszm sprszmx__local221_14 = sprszmx = (sprszm)sprxgf;
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      if (sprszmx__local221_14.spr_u2339_/* $VF was: spr⌹ */() != i) {
         return false;
      }

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprxgf sprxgfx = this.spr_u2031_[j].spr_u201C_/* $VF was: spr“ */();
         sprxgf sprxgfxx = sprszmx__local221_14.spr_u2031_[j].spr_u201C_/* $VF was: spr“ */();
         if (sprxgfx != sprxgfxx && !sprxgfx.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgfxx)) {
            return false;
         }
      }

      return true;
   }
}
