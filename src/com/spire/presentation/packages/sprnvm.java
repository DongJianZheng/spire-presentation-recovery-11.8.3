package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprnvm extends sprxgf implements sprju {
   public final int spr_u00B6_;
   public final int spr_u201C_;
   private static final int spr_u2018_ = 3;
   public final int spr_u2020_;
   private static final int spr_u2026_ = 1;
   private static final int spr_u203C_ = 2;
   private static final int spr_u201D_ = 4;
   public final sprco spr_u2031_;

   public static sprnvm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprnvm)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprnvm) {
               return (sprnvm)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return spr_u25A9__u2502_/* $VF was: spr▩│ */(spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1(>%2-w=8i4&9:#;\"*#i#(0.2-w&5#2*#i1;8$w+.=2\u0012\nsw"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0006x\u0006|\u001f}H|\ny\rp\u001c3\u0001}Ht\rg!}\u001bg\t}\u000bvR3"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprnvm)object;
      }
   }

   public static sprxgf spr_u06E9__u2503_/* $VF was: spr۩┃ */(int i, int j, byte[] abyte) {
      return new spredn(4, i, j, new sprfvg(abyte));
   }

   public abstract sprszm spr_u3004__u2502_/* $VF was: spr〄│ */(sprxgf sprxgf);

   public abstract String spr_u2532__u2502_/* $VF was: spr┲│ */();

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprnvm)) {
         return false;
      }

      sprnvm sprnvm = (sprnvm)sprxgf;
      if (this.spr_u2020_ == sprnvm.spr_u2020_ && this.spr_u201C_ == sprnvm.spr_u201C_) {
         if (this.spr_u00B6_ != sprnvm.spr_u00B6_ && this.spr_u2546__u222B_/* $VF was: spr╆∫ */() != sprnvm.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
            return false;
         }

         sprxgf sprxgfx = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
         sprxgf sprxgfxx = sprnvm.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
         if (sprxgfx == sprxgfxx) {
            return true;
         }

         if (!this.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
            try {
               byte[] abyte = this.spr_u2018_/* $VF was: spr‘ */();
               byte[] abyte1 = sprnvm.spr_u2018_/* $VF was: spr‘ */();
               return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
            } catch (IOException ioexception) {
               return false;
            }
         } else {
            return sprxgfx.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgfxx);
         }
      } else {
         return false;
      }
   }

   public abstract sprnvm spr_u2534__u2502_/* $VF was: spr┴│ */(int i, int j);

   @Override
   public sprju spr_u201C__u2013_/* $VF was: spr“– */(int i, int j) throws IOException {
      return this.spr_u25CD__u2502_/* $VF was: spr◍│ */(i, j);
   }

   public static sprxgf spr_u2539__u2502_/* $VF was: spr┹│ */(int i, int j, sprrvm sprrvm) {
      boolean flag = sprrvm.spr_u2339_/* $VF was: spr⌹ */() == 1;
      return flag ? new sprkdn(3, i, j, sprrvm.spr_u2534_/* $VF was: spr┴ */(0)) : new sprkdn(4, i, j, sprqen.spr_u2018__u2503_/* $VF was: spr‘┃ */(sprrvm));
   }

   @Override
   public sprju spr_u2553__u2013_/* $VF was: spr╓– */() throws IOException {
      return this.spr_u251E__u2502_/* $VF was: spr┞│ */();
   }

   public sprnvm(boolean i, int j, sprco sprco) {
      this((boolean)i, 128, j, sprco);
   }

   public static sprxgf spr_u25A6__u2502_/* $VF was: spr▦│ */(int i, int j, sprrvm sprrvm) {
      boolean flag = sprrvm.spr_u2339_/* $VF was: spr⌹ */() == 1;
      return flag ? new spredn(3, i, j, sprrvm.spr_u2534_/* $VF was: spr┴ */(0)) : new spredn(4, i, j, sprcan.spr_u2018__u2503_/* $VF was: spr‘┃ */(sprrvm));
   }

   public sprnvm(int i, int j, int k, sprco sprco) {
      if (null == sprco) {
         throw new NullPointerException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n8+=nw*6'9&#i5,w'\"%;"));
      }

      if (j != 0 && (j & 192) == j) {
         this.spr_u00B6_ = sprco instanceof sprlm ? 1 : i;
         this.spr_u201C_ = j;
         this.spr_u2020_ = k;
         this.spr_u2031_ = sprco;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0006e\t\u007f\u0001wHg\ttHp\u0004r\u001b`R3")).append(j).toString()
         );
      }
   }

   public sprxgf spr_u25A4__u2501_/* $VF was: spr▤━ */(boolean i, int j) {
      sprqbn sprqbn = sprlan.spr_u2534_/* $VF was: spr┴ */(j);
      if (null == sprqbn) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<9:\"9'&%=2-w\u001c\u0019\u0000\u0001\f\u0005\u001a\u0016\u0005w=6.w'\"$5,%sw"))
               .append(j)
               .toString()
         );
      } else {
         return this.spr_u2102__u2501_/* $VF was: sprℂ━ */((boolean)i, sprqbn);
      }
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprycn(this.spr_u00B6_, this.spr_u201C_, this.spr_u2020_, this.spr_u2031_);
   }

   public sprnvm spr_u251E__u2502_/* $VF was: spr┞│ */() {
      if (!this.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
         throw new IllegalStateException(
            sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007q\u0002v\u000bgHz\u0005c\u0004z\u000bz\u001c3E3\rk\u0018\u007f\u0001p\u0001gHv\u0010c\rp\u001cv\f=")
         );
      } else {
         return spr_u25A9__u2502_/* $VF was: spr▩│ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */());
      }
   }

   public static sprnvm spr_u322C__u20DD__u2440_/* $VF was: spr㈬⃝⑀ */(Object object, int i, int j) {
      if (object == null) {
         throw new NullPointerException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n8+=nw*6'9&#i5,w'\"%;"));
      } else {
         sprnvm sprnvm;
         if (!(sprnvm = spr_u2531__u201C_/* $VF was: spr┱“ */(object)).spr_u2476__u2013_/* $VF was: spr⑶– */(i, j)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0006v\u0010c\rp\u001cv\f3\u001cr\u000f3\u0001}Ht\rg!}\u001bg\t}\u000bvR3"))
                  .append(sprvan.spr_u2594__u2501_/* $VF was: spr▔━ */(sprnvm))
                  .toString()
            );
         } else {
            return sprnvm;
         }
      }
   }

   public static sprnvm spr_u233E__u224B_/* $VF was: spr⌾≋ */(Object object, int i) {
      if (object == null) {
         throw new NullPointerException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n8+=nw*6'9&#i5,w'\"%;"));
      } else {
         sprnvm sprnvm = spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         if (i != sprnvm.spr_u251D__u2013_/* $VF was: spr┝– */()) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0006v\u0010c\rp\u001cv\f3\u001cr\u000f3\u0001}Ht\rg!}\u001bg\t}\u000bvR3"))
                  .append(sprvan.spr_u2594__u2501_/* $VF was: spr▔━ */(sprnvm))
                  .toString()
            );
         } else {
            return sprnvm;
         }
      }
   }

   public sprqqe spr_u2525__u2502_/* $VF was: spr┥│ */() {
      if (!this.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
         throw new IllegalStateException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&5#2*#i>$'%>*>=wdw,/9; 4 #i21',4=2-y"));
      } else {
         return this.spr_u2031_ instanceof sprqqe ? (sprqqe)this.spr_u2031_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
      }
   }

   public boolean spr_u322D__u20DF__u2501_/* $VF was: spr㈭⃟━ */() {
      switch (this.spr_u00B6_) {
         case 3:
         case 4:

            return true;
         default:
            return false;
      }
   }

   @Override
   public sprco spr_u251E__u2013_/* $VF was: spr┞– */() throws IOException {
      return this.spr_u2525__u2502_/* $VF was: spr┥│ */();
   }

   @Override
   public sprco spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */(boolean i, int j) throws IOException {
      sprxgf sprxgf = this.spr_u25A4__u2501_/* $VF was: spr▤━ */((boolean)i, j);
      switch (j) {
         case 3:

            return ((sprgbf)sprxgf).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         case 4:
            return ((sproug)sprxgf).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         case 16:
            return ((sprszm)sprxgf).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         case 17:
            return ((spridn)sprxgf).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         default:
            return sprxgf;
      }
   }

   @Override
   public boolean spr_u2476__u2013_/* $VF was: spr⑶– */(int i, int j) {
      return this.spr_u201C_ == i && this.spr_u2020_ == j;
   }

   public boolean spr_u2546__u222B_/* $VF was: spr╆∫ */() {
      switch (this.spr_u00B6_) {
         case 1:
         case 3:

            return true;
         default:
            return false;
      }
   }

   @Override
   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2020_;
   }

   public sprnvm(boolean i, int j, int k, sprco sprco) {
      this(i ? 1 : 2, j, k, sprco);
   }

   public sprnvm spr_u25CD__u2502_/* $VF was: spr◍│ */(int i, int j) {
      if (i != 0 && (i & 192) == i) {
         switch (this.spr_u00B6_) {
            case 1:
               throw new IllegalStateException(
                  sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0007q\u0002v\u000bgHv\u0010c\u0004z\u000bz\u001c3E3\u0001~\u0018\u007f\u0001p\u0001gHv\u0010c\rp\u001cv\f="
                  )
               );
            case 2:

               return sprvan.spr_u215A__u2501_/* $VF was: spr⅚━ */(spr_u25A9__u2502_/* $VF was: spr▩│ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */()), i, j);
            default:
               return this.spr_u2534__u2502_/* $VF was: spr┴│ */(i, j);
         }
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 9?6%>-w+6:2i#(0i4%6:$sw")).append(i).toString());
      }
   }

   public static sprnvm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (128 != sprnvm.spr_u251D__u2013_/* $VF was: spr┝– */()) {
         throw new IllegalStateException(
            sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=? $i:,#!8-w&9%.i!(; 3i1&%i\u0014\u0006\u0019\u001d\u0012\u0011\u0003\u0016\u0004\u0019\u0012\n\u001e\u000f\u001e\nw=6.$"
            )
         );
      } else if (i) {
         return sprnvm.spr_u251E__u2502_/* $VF was: spr┞│ */();
      } else {
         throw new IllegalArgumentException(
            sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001c{\u0001`H~\rg\u0000|\f3\u0006|\u001c3\u001er\u0004z\f3\u000e|\u001a3\u0001~\u0018\u007f\u0001p\u0001g\u0004jHg\tt\u000fv\f3\u001cr\u000ft\rwH|\ny\rp\u001c`"
            )
         );
      }
   }

   @Override
   public boolean spr_u00AE__u00AC_/* $VF was: spr®¬ */(int i) {
      return this.spr_u201C_ == 128 && this.spr_u2020_ == i;
   }

   @Override
   public int spr_u251D__u2013_/* $VF was: spr┝– */() {
      return this.spr_u201C_;
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new spredn(this.spr_u00B6_, this.spr_u201C_, this.spr_u2020_, this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_ * 7919 ^ this.spr_u2020_ ^ (this.spr_u2546__u222B_/* $VF was: spr╆∫ */() ? 15 : 240) ^ this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().hashCode();
   }

   public sprxgf spr_u2102__u2501_/* $VF was: sprℂ━ */(boolean i, sprqbn sprqbn) {
      if (i) {
         if (!this.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
            throw new IllegalStateException(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&5#2*#i21'%>*>=wdw :9; 4 #i21',4=2-y"));
         } else {
            return sprqbn.spr_u25A9__u2502_/* $VF was: spr▩│ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */());
         }
      } else {
         if (1 == this.spr_u00B6_) {
            throw new IllegalStateException(
               sprmxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007q\u0002v\u000bgHv\u0010c\u0004z\u000bz\u001c3E3\u0001~\u0018\u007f\u0001p\u0001gHv\u0010c\rp\u001cv\f=")
            );
         }

         sprxgf sprxgf = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
         switch (this.spr_u00B6_) {
            case 3:

               return sprqbn.spr_u203C__u2503_/* $VF was: spr‼┃ */(this.spr_u3004__u2502_/* $VF was: spr〄│ */(sprxgf));
            case 4:
               if (sprxgf instanceof sprszm) {
                  return sprqbn.spr_u203C__u2503_/* $VF was: spr‼┃ */((sprszm)sprxgf);
               }

               return sprqbn.spr_u25A7__u2501_/* $VF was: spr▧━ */((sprfvg)sprxgf);
            default:
               return sprqbn.spr_u25A9__u2502_/* $VF was: spr▩│ */(sprxgf);
         }
      }
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprvan.spr_u224C__u2502_/* $VF was: spr≌│ */(this.spr_u201C_, this.spr_u2020_)).append(this.spr_u2031_).toString();
   }

   public sprqqe spr_u2444__u2502_/* $VF was: spr⑄│ */() {
      return this.spr_u2031_ instanceof sprqqe ? (sprqqe)this.spr_u2031_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   @Override
   public final sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this;
   }

   private static sprnvm spr_u25A9__u2502_(sprxgf arg0) {
      if (arg0 instanceof sprnvm) {
         return (sprnvm)arg0;
      } else {
         throw new IllegalStateException((new StringBuilder()).insert(0, sprmxe.spr_u2156__u201C_("f\u0006v\u0010c\rp\u001cv\f3\u0007q\u0002v\u000bgR3")).append(arg0.getClass().getName()).toString());
      }
   }
}
