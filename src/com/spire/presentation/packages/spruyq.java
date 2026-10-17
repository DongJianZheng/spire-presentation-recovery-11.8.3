package com.spire.presentation.packages;

public class spruyq extends sprcmq implements sprgga {
   private final Object spr_u00A7_;
   private int spr_u2046_;
   private spracr spr_u2122_;
   private String spr_u2021_;
   private spryyq spr_u2022_;
   private sprmgr spr_u00AE_;
   private sprvvq spr_u00A9_;
   private sprjbr spr_u2019_;
   private String spr_u00B6_;
   private String spr_u201C_;
   private sprhwq spr_u2018_;
   private sprycr spr_u2020_;
   private spryyq spr_u2026_;
   private final Object spr_u203C_ = new Object();
   private spracr[] spr_u201D_;
   private sprwvn spr_u2031_;

   public void spr_u2444__u252C_/* $VF was: spr⑄┬ */(String s) {
      this.spr_u2021_ = s;
   }

   public void spr_u250A__u252E_/* $VF was: spr┊┮ */(spryyq spryyq) {
      this.spr_u2022_ = spryyq;
   }

   public spruyq(sprjbr sprjbr) {
      this.spr_u00A7_ = new Object();
      this.spr_u00AE_ = new sprmgr(this);
      this.spr_u00A9_ = new sprvvq();
      this.spr_u2020_ = new sprycr(this);
      this.spr_u2018_ = new sprhwq(this);
      this.spr_u2019_ = sprjbr;
      this.spr_u2046_ = 0;
      this.spr_u2031_ = new sprwvn();
   }

   public void spr_u2553__u250E_/* $VF was: spr╓┎ */(String s) {
      this.spr_u00B6_ = s;
   }

   public spracr spr_u2519__u2538_/* $VF was: spr┙┸ */() {
      return this.spr_u2122_;
   }

   public void spr_u2557__u252D_/* $VF was: spr╗┭ */(String s) {
      this.spr_u201C_ = s;
      this.spr_u2046_ = this.spr_u257B__u252D_/* $VF was: spr╻┭ */(this.spr_u201C_);
   }

   public void spr_u224B__u252E_/* $VF was: spr≋┮ */(spryyq spryyq) {
      this.spr_u2026_ = spryyq;
   }

   public int spr_u257C__u2538_/* $VF was: spr╼┸ */(String s) {
      sprhwq a;
      spralq ax;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2122__u00AE_/* $VF was: spr™® */(), sprhwq.class)) != null
            && (ax = a.spr_u2502__u2538_/* $VF was: spr│┸ */()).containsKey(s)
         ? ((sprdfr)this.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u2103__u00A9_/* $VF was: spr℃© */((char)((Integer)ax.get(s)).intValue())).spr_u2540_/* $VF was: spr╀ */()
         : -1;
   }

   @Override
   public sprqxq spr_u21A0__u00AE_/* $VF was: spr↠® */(sprver sprver) {
      sprdfr sprdfr;
      if ((sprdfr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null) {
         return this.spr_u2505__u252D_/* $VF was: spr┅┭ */(sprdfr.spr_u2540_/* $VF was: spr╀ */());
      } else {
         sprzzq sprzzq;
         if ((sprzzq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprzzq.class)) != null) {
            return this.spr_u251C__u252E_/* $VF was: spr├┮ */(sprzzq.spr_u2540_/* $VF was: spr╀ */());
         } else {
            throw new sprqvq("Glyph ID is not supported for this font type.");
         }
      }
   }

   public sprvvq spr_u215A__u252C_/* $VF was: spr⅚┬ */() {
      return this.spr_u00A9_;
   }

   public sprwvn spr_u25A1__u252E_/* $VF was: spr□┮ */() {
      return this.spr_u2031_;
   }

   @Override
   public spryyq spr_u201C__u00AE_/* $VF was: spr“® */() {
      spruyq spruyq;
      if (this.spr_u2022_ == null) {
         synchronized (this.spr_u203C_) {
            if (this.spr_u2022_ == null) {
               this.spr_u2022_ = new spryyq(this.spr_u215A__u00A9_/* $VF was: spr⅚© */() != null ? this.spr_u215A__u00A9_/* $VF was: spr⅚© */() : "");
            }
         }

         spruyq = this;
      } else {
         spruyq = this;
      }

      return spruyq.spr_u2022_;
   }

   @Override
   public sprhar spr_u2544__u00AE_/* $VF was: spr╄® */() {
      return sprhar.spr_u203C_;
   }

   public void spr_u2242__u2539_/* $VF was: spr≂┹ */(spracr spracr) {
      this.spr_u2122_ = spracr;
   }

   @Override
   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return this.spr_u00B6_;
   }

   @Override
   public sprjbr spr_u244A__u00AE_/* $VF was: spr⑊® */() {
      return this.spr_u2019_;
   }

   public sprver spr_u258F__u2538_/* $VF was: spr▏┸ */(sprver sprver) {
      if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class) != null) {
         sprdfr sprdfr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class);
         if (this.spr_u215A__u252C_/* $VF was: spr⅚┬ */() == null
            || this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */() == null
            || this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u258E__u2538_/* $VF was: spr▎┸ */() == null
            || this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u258E__u2538_/* $VF was: spr▎┸ */().length <= sprdfr.spr_u2540_/* $VF was: spr╀ */()) {
            return sprver;
         }

         int a;
         return (a = this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u2517__u250E_/* $VF was: spr┗┎ */().spr_u258E__u2538_/* $VF was: spr▎┸ */()[sprdfr.spr_u2540_/* $VF was: spr╀ */()] & 65535) == 0
            ? sprver
            : new sprdfr(a);
      } else {
         return sprver;
      }
   }

   public void spr_u251F__u2538_/* $VF was: spr┟┸ */(spracr[] aspracr) {
      this.spr_u201D_ = aspracr;
   }

   public sprqxq spr_u2505__u252D_/* $VF was: spr┅┭ */(int i) {
      int j = 0;
      int k = 0;
      spracr a = this.spr_u2519__u2538_/* $VF was: spr┙┸ */();
      if (this.spr_u201D_ != null && this.spr_u201D_.length != 0) {
         if (!this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u233C__u2539_/* $VF was: spr⌼┹ */().spr_u203B__u2538_/* $VF was: spr※┸ */(i)) {
            return null;
         }

         byte ax;
         if (((ax = this.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u233C__u2539_/* $VF was: spr⌼┹ */().spr_u2042__u2538_/* $VF was: spr⁂┸ */(i)) & 255) < this.spr_u201D_.length) {
            a = this.spr_u201D_[ax & 0xFF];
         }
      }

      double d0 = a.spr_u2580__u2538_/* $VF was: spr▀┸ */().spr_u201D_;
      int[] aint2 = new int[1];
      boolean flag = true;
      aint2[0] = j;
      int[] aint1 = aint2;
      aint2 = new int[1];
      flag = true;
      aint2[0] = k;
      int[] ax = aint2;
      this.spr_u00A9_.spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2157__u2538_/* $VF was: spr⅗┸ */(i, aint1, ax);
      j = aint1[0];
      k = aint2[0];
      sprwfr sprwfr = new sprwfr(this.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u203C_);
      sprqxq sprqxq = new sprqxq();
      sprtwq axx = new sprtwq(sprwfr, this, a, sprqxq);
      sprwfr.spr_u2595__u252F_/* $VF was: spr▕┯ */(axx);
      axx.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2122__u2538_/* $VF was: spr™┸ */(d0);
      sprwfr.spr_u25CD__u00A9_/* $VF was: spr◍© */(new sprqdr(this.spr_u00A9_.spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2121__u2538_/* $VF was: spr℡┸ */(), j, k));
      return sprqxq;
   }

   @Override
   public String spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u201C_;
   }

   public sprqxq spr_u251C__u252E_/* $VF was: spr├┮ */(String s) {
      int a;
      return (a = this.spr_u257C__u2538_/* $VF was: spr╼┸ */(s)) != -1 ? this.spr_u2505__u252D_/* $VF was: spr┅┭ */(a) : null;
   }

   @Override
   public sprver[] spr_u25A6__u00A9_/* $VF was: spr▦© */() {
      sprver[] asprver1 = new sprver[this.spr_u00A9_.spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2120__u250D_/* $VF was: spr℠┍ */()];
      boolean flag = true;
      sprver[] asprver = asprver1;
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u00A9_.spr_u2511__u2538_/* $VF was: spr┑┸ */().spr_u2120__u250D_/* $VF was: spr℠┍ */(); k = ++a) {
         int l = i;
         sprdfr sprdfr = new sprdfr(a);
         i++;
         asprver[l] = sprdfr;
      }

      return asprver;
   }

   @Override
   public spriga spr_u00B6__u00AE_/* $VF was: spr¶® */() {
      return this.spr_u2020_;
   }

   @Override
   public double spr_u2103__u00AE_/* $VF was: spr℃® */(String s, double d0) {
      double d1 = 0.0;
      spralq spralq = ((sprhwq)this.spr_u2122__u00AE_/* $VF was: spr™® */()).spr_u222B__u00AE_/* $VF was: spr∫® */();

      int a;
      for (int j1 = a = 0; j1 < s.length(); j1 = ++a) {
         String[] ax;
         int j = (ax = sprizq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2476__u252C_/* $VF was: spr⑶┬ */(s.charAt(a))).length;

         int axx;
         for (int i1 = axx = 0; i1 < j; i1 = ++axx) {
            String s1 = ax[axx];
            if (spralq.containsKey(s1)) {
               int axxx = (Integer)spralq.get(s1);
               sprqxq axxxx;
               if ((axxxx = this.spr_u21A0__u00AE_/* $VF was: spr↠® */(new sprdfr(axxx))) != null) {
                  d1 += axxxx.spr_u2557__u2538_/* $VF was: spr╗┸ */();
                  break;
               }
            }
         }
      }

      return d1 * d0 / 1000.0;
   }

   @Override
   public String spr_u25A2__u00A9_/* $VF was: spr▢© */() {
      return this.spr_u2021_;
   }

   @Override
   public int spr_u2155__u00A9_/* $VF was: spr⅕© */() {
      return this.spr_u2046_;
   }

   @Override
   public sprxia spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u2018_;
   }

   @Override
   public spryaa spr_u246B__u00AE_/* $VF was: spr⑫® */() {
      return this.spr_u00AE_;
   }

   public spracr[] spr_u00AE__u2538_/* $VF was: spr®┸ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprtsq spr_u203C__u00AE_/* $VF was: spr‼® */() {
      return sprnwq.spr_u2023__u2538_/* $VF was: spr‣┸ */();
   }

   @Override
   public spryyq spr_u2547__u00AE_/* $VF was: spr╇® */() {
      spruyq spruyq;
      if (this.spr_u2026_ == null) {
         synchronized (this.spr_u00A7_) {
            if (this.spr_u2026_ == null) {
               this.spr_u2026_ = new spryyq(this.spr_u215A__u00A9_/* $VF was: spr⅚© */() != null ? this.spr_u215A__u00A9_/* $VF was: spr⅚© */() : "");
            }
         }

         spruyq = this;
      } else {
         spruyq = this;
      }

      return spruyq.spr_u2026_;
   }

   private int spr_u257B__u252D_(java.lang.String arg0) {
      int recoveredValue0 = 0;
      if (arg0 == null) {
         if (recoveredValue0 != 0) {
            return (int)(recoveredValue0);
         } else {
            int recoveredValue1 = 1;
            return (int)(recoveredValue1);
         }
      } else {
         java.lang.String recoveredValue2 = ((java.lang.String)(arg0)).toLowerCase();
         java.lang.String recoveredValue3 = recoveredValue2;
         java.lang.String recoveredValue4 = "italic";
         boolean recoveredValue5 = ((java.lang.String)(recoveredValue2)).contains((java.lang.CharSequence)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            java.lang.String recoveredValue6 = "bold";
            boolean recoveredValue7 = ((java.lang.String)(recoveredValue3)).contains((java.lang.CharSequence)(recoveredValue6));
            if ((recoveredValue7 ? 1 : 0) == 0) {
               if (recoveredValue0 != 0) {
                  return (int)(recoveredValue0);
               } else {
                  int recoveredValue8 = 1;
                  return (int)(recoveredValue8);
               }
            } else {
               int recoveredValue9 = (recoveredValue0 | 2);
               int recoveredValue10 = recoveredValue9;
               if (recoveredValue10 != 0) {
                  return (int)(recoveredValue10);
               } else {
                  int recoveredValue11 = 1;
                  return (int)(recoveredValue11);
               }
            }
         } else {
            int recoveredValue12 = (recoveredValue0 | 4);
            int recoveredValue13 = recoveredValue12;
            java.lang.String recoveredValue14 = "bold";
            boolean recoveredValue15 = ((java.lang.String)(recoveredValue3)).contains((java.lang.CharSequence)(recoveredValue14));
            if ((recoveredValue15 ? 1 : 0) == 0) {
               if (recoveredValue13 != 0) {
                  return (int)(recoveredValue13);
               } else {
                  int recoveredValue16 = 1;
                  return (int)(recoveredValue16);
               }
            } else {
               int recoveredValue17 = (recoveredValue13 | 2);
               int recoveredValue18 = recoveredValue17;
               if (recoveredValue18 != 0) {
                  return (int)(recoveredValue18);
               } else {
                  int recoveredValue19 = 1;
                  return (int)(recoveredValue19);
               }
            }
         }
      }
   }
}
