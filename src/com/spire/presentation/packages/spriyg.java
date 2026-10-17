package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class spriyg {
   public sprkfm spr_u201D_;
   public sprvbh spr_u2031_;

   public sprvbh spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

      public spriyg(com.spire.presentation.packages.sprmah arg0, com.spire.presentation.packages.sprvbh arg1, com.spire.presentation.packages.sprsm arg2, boolean arg3, com.spire.presentation.packages.sprysg arg4) throws com.spire.presentation.packages.sprtqg {
      super();
      com.spire.presentation.packages.sprvbh recoveredValue0 = com.spire.presentation.packages.spriyg.spr_u2159__u232C_((boolean)(arg3), (com.spire.presentation.packages.sprvbh)(arg1));
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprkfm recoveredValue1 = com.spire.presentation.packages.spriyg.spr_u2557__u232C_((boolean)(arg3), (com.spire.presentation.packages.sprmah)(arg0), (com.spire.presentation.packages.sprvbh)(arg1), (com.spire.presentation.packages.sprysg)(arg4), (com.spire.presentation.packages.sprsm)(arg2));
      this.spr_u201D_ = recoveredValue1;
      return;
   }


      public spriyg(int arg0, com.spire.presentation.packages.sprcrg arg1, java.lang.String arg2, com.spire.presentation.packages.sprhzg arg3, com.spire.presentation.packages.sprhzg arg4, com.spire.presentation.packages.sprtm arg5, com.spire.presentation.packages.sprysg arg6) throws com.spire.presentation.packages.sprtqg {
      this((int)(arg0), (com.spire.presentation.packages.sprcrg)(arg1), (java.lang.String)(arg2), (com.spire.presentation.packages.sprsm)(null), (com.spire.presentation.packages.sprhzg)(arg3), (com.spire.presentation.packages.sprhzg)(arg4), (com.spire.presentation.packages.sprtm)(arg5), (com.spire.presentation.packages.sprysg)(arg6));
      return;
   }


   public static spriyg spr_u2122__u232C_/* $VF was: spr™⌬ */(spriyg spriyg, sprvbh sprvbh) {
      if (sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */() != spriyg.spr_u2595__u2013_/* $VF was: spr▕– */()) {
         throw new IllegalArgumentException(sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("xxjTWn3y|=}rg=~|g~{"));
      } else {
         return new spriyg(spriyg.spr_u201D_, sprvbh);
      }
   }

   public sprpik spr_u3181__u2326_/* $VF was: sprㆁ⌦ */() {
      return this.spr_u201D_.spr_u3181__u2326_/* $VF was: sprㆁ⌦ */();
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2031_.spr_u2595__u2013_/* $VF was: spr▕– */();
   }

   public Iterator<String> spr_u2580__u232B_/* $VF was: spr▀⌫ */() {
      return this.spr_u2031_.spr_u2580__u232B_/* $VF was: spr▀⌫ */();
   }

   public boolean spr_u2018__u232C_/* $VF was: spr‘⌬ */() {
      int i;
      return (i = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */()) == 1 || i == 3 || i == 17 || i == 19 || i == 22 || i == 20;
   }

   public int spr_u21AE__u232C_/* $VF was: spr↮⌬ */() {
      return this.spr_u201D_.spr_u21AE__u232C_/* $VF was: spr↮⌬ */();
   }

   /** @deprecated */
   public static spriyg spr_u251D__u232C_/* $VF was: spr┝⌬ */(InputStream inputstream, sprrd sprrd, sprvbh sprvbh) throws IOException, sprtqg {
      return new sprpnk(null).spr_u2444__u2444_/* $VF was: spr⑄⑄ */(inputstream, sprrd, sprvbh);
   }

      public spriyg(com.spire.presentation.packages.sprkfm arg0, com.spire.presentation.packages.sprvbh arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }


   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprjah sprjah;
      (sprjah = com.spire.presentation.packages.sprjah.spr_u252B__u232C_/* $VF was: spr┫⌬ */(outputstream)).spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u201D_);
      if (this.spr_u2031_.spr_u233B_ != null) {
         sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u2031_.spr_u233B_);
      }

      int j;
      if (this.spr_u2031_.spr_u232D_ == null) {
         for (int j1 = j = 0; j1 != this.spr_u2031_.spr_u222E_.size(); j1 = j) {
            Object object = this.spr_u2031_.spr_u222E_.get(j);
            j++;
            ((sprzyg)object).spr_u251C__u2023_/* $VF was: spr├‣ */(sprjah);
         }

         for (int k = j = 0; k != this.spr_u2031_.spr_u224C_.size(); k = ++j) {
            spriyg spriyg;
            if (this.spr_u2031_.spr_u224C_.get(j) instanceof sprdbm) {
               sprdbm sprdbm = (sprdbm)this.spr_u2031_.spr_u224C_.get(j);
               spriyg = this;
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(sprdbm);
            } else {
               sprnvg sprnvg = (sprnvg)this.spr_u2031_.spr_u224C_.get(j);
               spriyg = this;
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(new sprnzl(sprnvg.spr_u2121__u232B_/* $VF was: spr℡⌫ */()));
            }

            if (spriyg.spr_u2031_.spr_u201D_.get(j) != null) {
               sprjah.spr_u2595__u232B_/* $VF was: spr▕⌫ */(this.spr_u2031_.spr_u201D_.get(j));
            }

            List list = this.spr_u2031_.spr_u2020_.get(j);

            int i;
            for (int l = i = 0; l != list.size(); l = i) {
               Object object1 = list.get(i);
               i++;
               ((sprzyg)object1).spr_u251C__u2023_/* $VF was: spr├‣ */(sprjah);
            }
         }
      } else {
         for (int i1 = j = 0; i1 != this.spr_u2031_.spr_u232D_.size(); i1 = j) {
            Object object2 = this.spr_u2031_.spr_u232D_.get(j);
            j++;
            ((sprzyg)object2).spr_u251C__u2023_/* $VF was: spr├‣ */(sprjah);
         }
      }
   }

   public byte[] spr_u2326__u222C_/* $VF was: spr⌦∬ */() {
      return this.spr_u2031_.spr_u2326__u222C_/* $VF was: spr⌦∬ */();
   }

   public sprcrg spr_u2476__u232C_/* $VF was: spr⑶⌬ */(sprgwg sprgwg) throws sprtqg {
      return new sprcrg(this.spr_u2157_/* $VF was: spr⅗ */(), this.spr_u2013__u232C_/* $VF was: spr–⌬ */(sprgwg));
   }

      public spriyg(int arg0, com.spire.presentation.packages.sprcrg arg1, java.lang.String arg2, com.spire.presentation.packages.sprsm arg3, com.spire.presentation.packages.sprhzg arg4, com.spire.presentation.packages.sprhzg arg5, com.spire.presentation.packages.sprtm arg6, com.spire.presentation.packages.sprysg arg7) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprmah recoveredValue0 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
      com.spire.presentation.packages.sprvbh recoveredValue1 = com.spire.presentation.packages.spriyg.spr_u3180__u232B_((int)(arg0), (com.spire.presentation.packages.sprcrg)(arg1), (java.lang.String)(arg2), (com.spire.presentation.packages.sprhzg)(arg4), (com.spire.presentation.packages.sprhzg)(arg5), (com.spire.presentation.packages.sprtm)(arg6));
      this((com.spire.presentation.packages.sprmah)(recoveredValue0), (com.spire.presentation.packages.sprvbh)(recoveredValue1), (com.spire.presentation.packages.sprsm)(arg3), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprysg)(arg7));
      return;
   }


   public boolean spr_u222B__u232C_/* $VF was: spr∫⌬ */() {
      byte[] abyte;
      return (abyte = this.spr_u201D_.spr_u215E__u246B_/* $VF was: spr⅞⑫ */()) == null || abyte.length < 1;
   }

   public static spriyg spr_u254B__u232C_/* $VF was: spr╋⌬ */(spriyg spriyg, sprgwg sprgwg, sprysg sprysg) throws sprtqg {
      return spr_u253D__u232C_/* $VF was: spr┽⌬ */(spriyg, sprgwg, sprysg, null);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static com.spire.presentation.packages.spriyg spr_u253D__u232C_(com.spire.presentation.packages.spriyg arg0, com.spire.presentation.packages.sprgwg arg1, com.spire.presentation.packages.sprysg arg2, com.spire.presentation.packages.sprsm arg3) throws com.spire.presentation.packages.sprtqg {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u222B__u232C_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprtqg recoveredValue4 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("g-)2{+\u007f#}'))l;)+gb}*`1)\u0011l!{'}\tl;)o)2| e+jbb'pby0l1l,}bf,e;'"))))));
         throw recoveredValue4;
      }
      byte[] recoveredValue5 = arg0.spr_u258A__u232C_((com.spire.presentation.packages.sprgwg)(arg1));
      byte[] recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkfm recoveredValue7 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprkfm)(recoveredValue7)).spr_u21AE__u232C_();
      int recoveredValue9 = recoveredValue8;
      java.lang.Object recoveredValue10 = null;
      java.lang.Object recoveredValue11 = null;
      int recoveredValue12 = 0;
      if (arg2 == null) {
         int recoveredValue13 = 0;
         com.spire.presentation.packages.sprkfm recoveredValue14 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprkfm)(recoveredValue14)).spr_u21AE__u232C_();
         if (recoveredValue15 != 254) {
            byte[] recoveredValue16 = recoveredValue6;
            com.spire.presentation.packages.sprkfm recoveredValue17 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
            boolean recoveredValue18 = ((java.lang.Object)(recoveredValue17) instanceof com.spire.presentation.packages.sprwem);
            if ((recoveredValue18 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprkfm recoveredValue22 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue13), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue16));
               com.spire.presentation.packages.sprkfm recoveredValue23 = recoveredValue22;
               com.spire.presentation.packages.spriyg recoveredValue26 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue23), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
               return (com.spire.presentation.packages.spriyg)(recoveredValue26);
            } else {
               com.spire.presentation.packages.sprwem recoveredValue30 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue13), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue16));
               com.spire.presentation.packages.sprwem recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.spriyg recoveredValue34 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue31), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
               return (com.spire.presentation.packages.spriyg)(recoveredValue34);
            }
         } else {
            int recoveredValue35 = recoveredValue6.length;
            int recoveredValue36 = (recoveredValue35 - 18);
            byte[] recoveredValue37 = new byte[recoveredValue36];
            byte[] recoveredValue38 = recoveredValue37;
            int recoveredValue39 = recoveredValue38.length;
            int recoveredValue40 = (recoveredValue39 - 2);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(recoveredValue38), (int)(0), (int)(recoveredValue40));
            int recoveredValue41 = recoveredValue38.length;
            int recoveredValue42 = (recoveredValue41 - 2);
            byte[] recoveredValue43 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue38), (int)(recoveredValue42));
            byte[] recoveredValue44 = recoveredValue43;
            int recoveredValue45 = recoveredValue38.length;
            int recoveredValue46 = (recoveredValue45 - 2);
            byte recoveredValue47 = recoveredValue44[0];
            recoveredValue38[recoveredValue46] = recoveredValue47;
            int recoveredValue48 = recoveredValue38.length;
            int recoveredValue49 = (recoveredValue48 - 1);
            byte recoveredValue50 = recoveredValue44[1];
            recoveredValue38[recoveredValue49] = recoveredValue50;
            com.spire.presentation.packages.sprkfm recoveredValue51 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
            boolean recoveredValue52 = ((java.lang.Object)(recoveredValue51) instanceof com.spire.presentation.packages.sprwem);
            if ((recoveredValue52 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprkfm recoveredValue56 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue13), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue38));
               com.spire.presentation.packages.sprkfm recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.spriyg recoveredValue60 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue57), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
               return (com.spire.presentation.packages.spriyg)(recoveredValue60);
            } else {
               com.spire.presentation.packages.sprwem recoveredValue64 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue13), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue38));
               com.spire.presentation.packages.sprwem recoveredValue65 = recoveredValue64;
               com.spire.presentation.packages.spriyg recoveredValue68 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue65), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
               return (com.spire.presentation.packages.spriyg)(recoveredValue68);
            }
         }
      } else {
         int recoveredValue69 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
         if (recoveredValue69 != 0) {
            com.spire.presentation.packages.sprkfm recoveredValue70 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
            com.spire.presentation.packages.sprifm recoveredValue71 = ((com.spire.presentation.packages.sprkfm)(recoveredValue70)).spr_u2504__u2326_();
            int recoveredValue72 = ((com.spire.presentation.packages.sprifm)(recoveredValue71)).spr_u201D_();
            if (recoveredValue72 >= 4) {
               if (recoveredValue9 != 0) {
                  int recoveredValue73 = recoveredValue6.length;
                  byte[] recoveredValue74 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u251B__u232B_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue73));
                  byte[] recoveredValue75 = recoveredValue74;
                  byte[] recoveredValue76 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2508__u2326_();
                  byte[] recoveredValue77 = recoveredValue76;
                  com.spire.presentation.packages.sprpik recoveredValue78 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u3181__u2326_();
                  com.spire.presentation.packages.sprpik recoveredValue79 = recoveredValue78;
                  int recoveredValue80 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
                  int recoveredValue81 = recoveredValue80;
                  com.spire.presentation.packages.sprkfm recoveredValue82 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
                  boolean recoveredValue83 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprwem);
                  if ((recoveredValue83 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprkfm recoveredValue87 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue81), (int)(recoveredValue9), (com.spire.presentation.packages.sprpik)(recoveredValue79), (byte[])(recoveredValue77), (byte[])(recoveredValue75));
                     com.spire.presentation.packages.sprkfm recoveredValue88 = recoveredValue87;
                     com.spire.presentation.packages.spriyg recoveredValue91 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue88), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                     return (com.spire.presentation.packages.spriyg)(recoveredValue91);
                  } else {
                     com.spire.presentation.packages.sprwem recoveredValue95 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue81), (int)(recoveredValue9), (com.spire.presentation.packages.sprpik)(recoveredValue79), (byte[])(recoveredValue77), (byte[])(recoveredValue75));
                     com.spire.presentation.packages.sprwem recoveredValue96 = recoveredValue95;
                     com.spire.presentation.packages.spriyg recoveredValue99 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue96), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                     return (com.spire.presentation.packages.spriyg)(recoveredValue99);
                  }
               } else {
                  if (arg3 == null) {
                     int recoveredValue100 = 255;
                     int recoveredValue101 = recoveredValue6.length;
                     byte[] recoveredValue102 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u251B__u232B_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue101));
                     byte[] recoveredValue103 = recoveredValue102;
                     byte[] recoveredValue104 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2508__u2326_();
                     byte[] recoveredValue105 = recoveredValue104;
                     com.spire.presentation.packages.sprpik recoveredValue106 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u3181__u2326_();
                     com.spire.presentation.packages.sprpik recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
                     int recoveredValue109 = recoveredValue108;
                     com.spire.presentation.packages.sprkfm recoveredValue110 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
                     boolean recoveredValue111 = ((java.lang.Object)(recoveredValue110) instanceof com.spire.presentation.packages.sprwem);
                     if ((recoveredValue111 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprkfm recoveredValue115 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue109), (int)(recoveredValue100), (com.spire.presentation.packages.sprpik)(recoveredValue107), (byte[])(recoveredValue105), (byte[])(recoveredValue103));
                        com.spire.presentation.packages.sprkfm recoveredValue116 = recoveredValue115;
                        com.spire.presentation.packages.spriyg recoveredValue119 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue116), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                        return (com.spire.presentation.packages.spriyg)(recoveredValue119);
                     } else {
                        com.spire.presentation.packages.sprwem recoveredValue123 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue109), (int)(recoveredValue100), (com.spire.presentation.packages.sprpik)(recoveredValue107), (byte[])(recoveredValue105), (byte[])(recoveredValue103));
                        com.spire.presentation.packages.sprwem recoveredValue124 = recoveredValue123;
                        com.spire.presentation.packages.spriyg recoveredValue127 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue124), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                        return (com.spire.presentation.packages.spriyg)(recoveredValue127);
                     }
                  } else {
                     int recoveredValue128 = ((com.spire.presentation.packages.sprsm)(arg3)).spr_u250F_();
                     if (!(recoveredValue128 == 2)) {
                        java.lang.IllegalArgumentException recoveredValue132 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("r}qj=@UR0\"=`hcm|ogxw=ura=puv~xnfp`"))))));
                        throw recoveredValue132;
                     }
                     int recoveredValue133 = 254;
                     int recoveredValue134 = recoveredValue6.length;
                     byte[] recoveredValue135 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(arg3), (byte[])(recoveredValue6), (int)(recoveredValue134));
                     byte[] recoveredValue136 = recoveredValue135;
                     byte[] recoveredValue137 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue6), (byte[])(recoveredValue136));
                     byte[] recoveredValue138 = recoveredValue137;
                     int recoveredValue139 = recoveredValue138.length;
                     byte[] recoveredValue140 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u251B__u232B_((byte[])(recoveredValue138), (int)(0), (int)(recoveredValue139));
                     byte[] recoveredValue141 = recoveredValue140;
                     byte[] recoveredValue142 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2508__u2326_();
                     byte[] recoveredValue143 = recoveredValue142;
                     com.spire.presentation.packages.sprpik recoveredValue144 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u3181__u2326_();
                     com.spire.presentation.packages.sprpik recoveredValue145 = recoveredValue144;
                     int recoveredValue146 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
                     int recoveredValue147 = recoveredValue146;
                     com.spire.presentation.packages.sprkfm recoveredValue148 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
                     boolean recoveredValue149 = ((java.lang.Object)(recoveredValue148) instanceof com.spire.presentation.packages.sprwem);
                     if ((recoveredValue149 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprkfm recoveredValue153 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue147), (int)(recoveredValue133), (com.spire.presentation.packages.sprpik)(recoveredValue145), (byte[])(recoveredValue143), (byte[])(recoveredValue141));
                        com.spire.presentation.packages.sprkfm recoveredValue154 = recoveredValue153;
                        com.spire.presentation.packages.spriyg recoveredValue157 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue154), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                        return (com.spire.presentation.packages.spriyg)(recoveredValue157);
                     } else {
                        com.spire.presentation.packages.sprwem recoveredValue161 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue147), (int)(recoveredValue133), (com.spire.presentation.packages.sprpik)(recoveredValue145), (byte[])(recoveredValue143), (byte[])(recoveredValue141));
                        com.spire.presentation.packages.sprwem recoveredValue162 = recoveredValue161;
                        com.spire.presentation.packages.spriyg recoveredValue165 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue162), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                        return (com.spire.presentation.packages.spriyg)(recoveredValue165);
                     }
                  }
               }
            } else {
               if (recoveredValue9 != 0) {
                  byte[] recoveredValue166 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2447_();
                  byte[] recoveredValue167 = recoveredValue166;
                  int recoveredValue168 = recoveredValue6.length;
                  byte[] recoveredValue169 = new byte[recoveredValue168];
                  byte[] recoveredValue170 = recoveredValue169;
                  int recoveredValue171 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2541__u2013_();
                  if (!(recoveredValue171 == 1)) {
                     com.spire.presentation.packages.sprtqg recoveredValue175 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("^Y&=Wttx`i3^rqph\u007f|gra=axbhzovy3{|o3kvo`t|s3.3vvd3x}~adci|o="))))));
                     throw recoveredValue175;
                  }
                  int recoveredValue176 = 0;
                  int recoveredValue177 = 0;
                  byte[] recoveredValue178 = (byte[])((byte[])(recoveredValue10));
                  int recoveredValue179 = (int)(recoveredValue176);
                  int recoveredValue180 = (int)(recoveredValue177);
                  int recoveredValue181 = (int)(0);
                  looprecoveredValue182: while (true) {
                     if (recoveredValue181 == 4) {
                        byte recoveredValue183 = recoveredValue6[recoveredValue179];
                        recoveredValue170[recoveredValue179] = recoveredValue183;
                        int recoveredValue184 = (recoveredValue179 + 1);
                        int recoveredValue185 = (recoveredValue179 + 1);
                        byte recoveredValue186 = recoveredValue6[recoveredValue185];
                        recoveredValue170[recoveredValue184] = recoveredValue186;
                        com.spire.presentation.packages.sprpik recoveredValue187 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u3181__u2326_();
                        com.spire.presentation.packages.sprpik recoveredValue188 = recoveredValue187;
                        int recoveredValue189 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
                        int recoveredValue190 = recoveredValue189;
                        com.spire.presentation.packages.sprkfm recoveredValue191 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
                        boolean recoveredValue192 = ((java.lang.Object)(recoveredValue191) instanceof com.spire.presentation.packages.sprwem);
                        if ((recoveredValue192 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkfm recoveredValue196 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue190), (int)(recoveredValue9), (com.spire.presentation.packages.sprpik)(recoveredValue188), (byte[])(recoveredValue178), (byte[])(recoveredValue170));
                           com.spire.presentation.packages.sprkfm recoveredValue197 = recoveredValue196;
                           com.spire.presentation.packages.spriyg recoveredValue200 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue197), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                           return (com.spire.presentation.packages.spriyg)(recoveredValue200);
                        } else {
                           com.spire.presentation.packages.sprwem recoveredValue204 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue190), (int)(recoveredValue9), (com.spire.presentation.packages.sprpik)(recoveredValue188), (byte[])(recoveredValue178), (byte[])(recoveredValue170));
                           com.spire.presentation.packages.sprwem recoveredValue205 = recoveredValue204;
                           com.spire.presentation.packages.spriyg recoveredValue208 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue205), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                           return (com.spire.presentation.packages.spriyg)(recoveredValue208);
                        }
                     } else {
                        byte recoveredValue209 = recoveredValue6[recoveredValue179];
                        int recoveredValue210 = (recoveredValue209 & 255);
                        int recoveredValue211 = (recoveredValue210 << 8);
                        int recoveredValue212 = (recoveredValue179 + 1);
                        byte recoveredValue213 = recoveredValue6[recoveredValue212];
                        int recoveredValue214 = (recoveredValue213 & 255);
                        int recoveredValue215 = (recoveredValue211 | recoveredValue214);
                        int recoveredValue216 = (recoveredValue215 + 7);
                        int recoveredValue217 = (recoveredValue216 / 8);
                        int recoveredValue218 = recoveredValue217;
                        byte recoveredValue219 = recoveredValue6[recoveredValue179];
                        recoveredValue170[recoveredValue179] = recoveredValue219;
                        int recoveredValue220 = (recoveredValue179 + 1);
                        int recoveredValue221 = (recoveredValue179 + 1);
                        byte recoveredValue222 = recoveredValue6[recoveredValue221];
                        recoveredValue170[recoveredValue220] = recoveredValue222;
                        int recoveredValue223 = recoveredValue6.length;
                        int recoveredValue224 = (recoveredValue179 + 2);
                        int recoveredValue225 = (recoveredValue223 - recoveredValue224);
                        if (!(recoveredValue218 <= recoveredValue225)) {
                           com.spire.presentation.packages.sprtqg recoveredValue229 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("f7}bf$)0h,n')'g!E'gbo-|,mb`,)0h5B'p\u0006h6h"))))));
                           throw recoveredValue229;
                        }
                        if (recoveredValue180 != 0) {
                           int recoveredValue230 = recoveredValue178.length;
                           byte[] recoveredValue231 = new byte[recoveredValue230];
                           byte[] recoveredValue232 = recoveredValue231;
                           int recoveredValue233 = recoveredValue178.length;
                           int recoveredValue234 = (recoveredValue179 - recoveredValue233);
                           int recoveredValue235 = recoveredValue232.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue170), (int)(recoveredValue234), (java.lang.Object)(recoveredValue232), (int)(0), (int)(recoveredValue235));
                           int recoveredValue236 = (recoveredValue179 + 2);
                           byte[] recoveredValue237 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2580__u2326_((byte[])(recoveredValue167), (byte[])(recoveredValue232), (byte[])(recoveredValue6), (int)(recoveredValue236), (int)(recoveredValue218));
                           byte[] recoveredValue238 = recoveredValue237;
                           int recoveredValue239 = (recoveredValue179 + 2);
                           int recoveredValue240 = recoveredValue238.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue237), (int)(0), (java.lang.Object)(recoveredValue170), (int)(recoveredValue239), (int)(recoveredValue240));
                           int recoveredValue241 = recoveredValue180 + (1);
                           int recoveredValue242 = (2 + recoveredValue218);
                           int recoveredValue243 = (recoveredValue179 + recoveredValue242);
                           int recoveredValue244 = recoveredValue243;
                           byte[] recoveredValue245 = (byte[])(recoveredValue178);
                           int recoveredValue246 = (int)(recoveredValue244);
                           int recoveredValue247 = (int)(recoveredValue241);
                           int recoveredValue248 = (int)(recoveredValue241);
                           recoveredValue178 = recoveredValue245;
                           recoveredValue179 = recoveredValue246;
                           recoveredValue180 = recoveredValue247;
                           recoveredValue181 = recoveredValue248;
                           continue looprecoveredValue182;
                        } else {
                           int recoveredValue249 = (recoveredValue179 + 2);
                           byte[] recoveredValue250 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u232E__u2326_((byte[])(recoveredValue167), (byte[])(recoveredValue6), (int)(recoveredValue249), (int)(recoveredValue218));
                           byte[] recoveredValue251 = recoveredValue250;
                           byte[] recoveredValue252 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2508__u2326_();
                           byte[] recoveredValue253 = recoveredValue252;
                           int recoveredValue254 = (recoveredValue179 + 2);
                           int recoveredValue255 = recoveredValue251.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue251), (int)(0), (java.lang.Object)(recoveredValue170), (int)(recoveredValue254), (int)(recoveredValue255));
                           int recoveredValue256 = recoveredValue180 + (1);
                           int recoveredValue257 = (2 + recoveredValue218);
                           int recoveredValue258 = (recoveredValue179 + recoveredValue257);
                           int recoveredValue259 = recoveredValue258;
                           byte[] recoveredValue260 = (byte[])(recoveredValue253);
                           int recoveredValue261 = (int)(recoveredValue259);
                           int recoveredValue262 = (int)(recoveredValue256);
                           int recoveredValue263 = (int)(recoveredValue256);
                           recoveredValue178 = recoveredValue260;
                           recoveredValue179 = recoveredValue261;
                           recoveredValue180 = recoveredValue262;
                           recoveredValue181 = recoveredValue263;
                           continue looprecoveredValue182;
                        }
                     }
                  }
               } else {
                  int recoveredValue264 = 255;
                  byte[] recoveredValue265 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2447_();
                  byte[] recoveredValue266 = recoveredValue265;
                  int recoveredValue267 = recoveredValue6.length;
                  byte[] recoveredValue268 = new byte[recoveredValue267];
                  byte[] recoveredValue269 = recoveredValue268;
                  int recoveredValue270 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2541__u2013_();
                  if (!(recoveredValue270 == 1)) {
                     com.spire.presentation.packages.sprtqg recoveredValue274 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("^Y&=Wttx`i3^rqph\u007f|gra=axbhzovy3{|o3kvo`t|s3.3vvd3x}~adci|o="))))));
                     throw recoveredValue274;
                  }
                  int recoveredValue275 = 0;
                  int recoveredValue276 = 0;
                  byte[] recoveredValue277 = (byte[])((byte[])(recoveredValue10));
                  int recoveredValue278 = (int)(recoveredValue275);
                  int recoveredValue279 = (int)(recoveredValue276);
                  int recoveredValue280 = (int)(0);
                  looprecoveredValue281: while (true) {
                     if (recoveredValue280 == 4) {
                        byte recoveredValue282 = recoveredValue6[recoveredValue278];
                        recoveredValue269[recoveredValue278] = recoveredValue282;
                        int recoveredValue283 = (recoveredValue278 + 1);
                        int recoveredValue284 = (recoveredValue278 + 1);
                        byte recoveredValue285 = recoveredValue6[recoveredValue284];
                        recoveredValue269[recoveredValue283] = recoveredValue285;
                        com.spire.presentation.packages.sprpik recoveredValue286 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u3181__u2326_();
                        com.spire.presentation.packages.sprpik recoveredValue287 = recoveredValue286;
                        int recoveredValue288 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u250F_();
                        int recoveredValue289 = recoveredValue288;
                        com.spire.presentation.packages.sprkfm recoveredValue290 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
                        boolean recoveredValue291 = ((java.lang.Object)(recoveredValue290) instanceof com.spire.presentation.packages.sprwem);
                        if ((recoveredValue291 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkfm recoveredValue295 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue289), (int)(recoveredValue264), (com.spire.presentation.packages.sprpik)(recoveredValue287), (byte[])(recoveredValue277), (byte[])(recoveredValue269));
                           com.spire.presentation.packages.sprkfm recoveredValue296 = recoveredValue295;
                           com.spire.presentation.packages.spriyg recoveredValue299 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue296), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                           return (com.spire.presentation.packages.spriyg)(recoveredValue299);
                        } else {
                           com.spire.presentation.packages.sprwem recoveredValue303 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue289), (int)(recoveredValue264), (com.spire.presentation.packages.sprpik)(recoveredValue287), (byte[])(recoveredValue277), (byte[])(recoveredValue269));
                           com.spire.presentation.packages.sprwem recoveredValue304 = recoveredValue303;
                           com.spire.presentation.packages.spriyg recoveredValue307 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue304), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                           return (com.spire.presentation.packages.spriyg)(recoveredValue307);
                        }
                     } else {
                        byte recoveredValue308 = recoveredValue6[recoveredValue278];
                        int recoveredValue309 = (recoveredValue308 & 255);
                        int recoveredValue310 = (recoveredValue309 << 8);
                        int recoveredValue311 = (recoveredValue278 + 1);
                        byte recoveredValue312 = recoveredValue6[recoveredValue311];
                        int recoveredValue313 = (recoveredValue312 & 255);
                        int recoveredValue314 = (recoveredValue310 | recoveredValue313);
                        int recoveredValue315 = (recoveredValue314 + 7);
                        int recoveredValue316 = (recoveredValue315 / 8);
                        int recoveredValue317 = recoveredValue316;
                        byte recoveredValue318 = recoveredValue6[recoveredValue278];
                        recoveredValue269[recoveredValue278] = recoveredValue318;
                        int recoveredValue319 = (recoveredValue278 + 1);
                        int recoveredValue320 = (recoveredValue278 + 1);
                        byte recoveredValue321 = recoveredValue6[recoveredValue320];
                        recoveredValue269[recoveredValue319] = recoveredValue321;
                        int recoveredValue322 = recoveredValue6.length;
                        int recoveredValue323 = (recoveredValue278 + 2);
                        int recoveredValue324 = (recoveredValue322 - recoveredValue323);
                        if (!(recoveredValue317 <= recoveredValue324)) {
                           com.spire.presentation.packages.sprtqg recoveredValue328 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("f7}bf$)0h,n')'g!E'gbo-|,mb`,)0h5B'p\u0006h6h"))))));
                           throw recoveredValue328;
                        }
                        if (recoveredValue279 != 0) {
                           int recoveredValue329 = recoveredValue277.length;
                           byte[] recoveredValue330 = new byte[recoveredValue329];
                           byte[] recoveredValue331 = recoveredValue330;
                           int recoveredValue332 = recoveredValue277.length;
                           int recoveredValue333 = (recoveredValue278 - recoveredValue332);
                           int recoveredValue334 = recoveredValue331.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue269), (int)(recoveredValue333), (java.lang.Object)(recoveredValue331), (int)(0), (int)(recoveredValue334));
                           int recoveredValue335 = (recoveredValue278 + 2);
                           byte[] recoveredValue336 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2580__u2326_((byte[])(recoveredValue266), (byte[])(recoveredValue331), (byte[])(recoveredValue6), (int)(recoveredValue335), (int)(recoveredValue317));
                           byte[] recoveredValue337 = recoveredValue336;
                           int recoveredValue338 = (recoveredValue278 + 2);
                           int recoveredValue339 = recoveredValue337.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue336), (int)(0), (java.lang.Object)(recoveredValue269), (int)(recoveredValue338), (int)(recoveredValue339));
                           int recoveredValue340 = recoveredValue279 + (1);
                           int recoveredValue341 = (2 + recoveredValue317);
                           int recoveredValue342 = (recoveredValue278 + recoveredValue341);
                           int recoveredValue343 = recoveredValue342;
                           byte[] recoveredValue344 = (byte[])(recoveredValue277);
                           int recoveredValue345 = (int)(recoveredValue343);
                           int recoveredValue346 = (int)(recoveredValue340);
                           int recoveredValue347 = (int)(recoveredValue340);
                           recoveredValue277 = recoveredValue344;
                           recoveredValue278 = recoveredValue345;
                           recoveredValue279 = recoveredValue346;
                           recoveredValue280 = recoveredValue347;
                           continue looprecoveredValue281;
                        } else {
                           int recoveredValue348 = (recoveredValue278 + 2);
                           byte[] recoveredValue349 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u232E__u2326_((byte[])(recoveredValue266), (byte[])(recoveredValue6), (int)(recoveredValue348), (int)(recoveredValue317));
                           byte[] recoveredValue350 = recoveredValue349;
                           byte[] recoveredValue351 = ((com.spire.presentation.packages.sprysg)(arg2)).spr_u2508__u2326_();
                           byte[] recoveredValue352 = recoveredValue351;
                           int recoveredValue353 = (recoveredValue278 + 2);
                           int recoveredValue354 = recoveredValue350.length;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue350), (int)(0), (java.lang.Object)(recoveredValue269), (int)(recoveredValue353), (int)(recoveredValue354));
                           int recoveredValue355 = recoveredValue279 + (1);
                           int recoveredValue356 = (2 + recoveredValue317);
                           int recoveredValue357 = (recoveredValue278 + recoveredValue356);
                           int recoveredValue358 = recoveredValue357;
                           byte[] recoveredValue359 = (byte[])(recoveredValue352);
                           int recoveredValue360 = (int)(recoveredValue358);
                           int recoveredValue361 = (int)(recoveredValue355);
                           int recoveredValue362 = (int)(recoveredValue355);
                           recoveredValue277 = recoveredValue359;
                           recoveredValue278 = recoveredValue360;
                           recoveredValue279 = recoveredValue361;
                           recoveredValue280 = recoveredValue362;
                           continue looprecoveredValue281;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue363 = 0;
            com.spire.presentation.packages.sprkfm recoveredValue364 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
            int recoveredValue365 = ((com.spire.presentation.packages.sprkfm)(recoveredValue364)).spr_u21AE__u232C_();
            if (recoveredValue365 != 254) {
               byte[] recoveredValue366 = recoveredValue6;
               com.spire.presentation.packages.sprkfm recoveredValue367 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
               boolean recoveredValue368 = ((java.lang.Object)(recoveredValue367) instanceof com.spire.presentation.packages.sprwem);
               if ((recoveredValue368 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprkfm recoveredValue372 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue363), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue366));
                  com.spire.presentation.packages.sprkfm recoveredValue373 = recoveredValue372;
                  com.spire.presentation.packages.spriyg recoveredValue376 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue373), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                  return (com.spire.presentation.packages.spriyg)(recoveredValue376);
               } else {
                  com.spire.presentation.packages.sprwem recoveredValue380 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue363), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue366));
                  com.spire.presentation.packages.sprwem recoveredValue381 = recoveredValue380;
                  com.spire.presentation.packages.spriyg recoveredValue384 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue381), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                  return (com.spire.presentation.packages.spriyg)(recoveredValue384);
               }
            } else {
               int recoveredValue385 = recoveredValue6.length;
               int recoveredValue386 = (recoveredValue385 - 18);
               byte[] recoveredValue387 = new byte[recoveredValue386];
               byte[] recoveredValue388 = recoveredValue387;
               int recoveredValue389 = recoveredValue388.length;
               int recoveredValue390 = (recoveredValue389 - 2);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(recoveredValue388), (int)(0), (int)(recoveredValue390));
               int recoveredValue391 = recoveredValue388.length;
               int recoveredValue392 = (recoveredValue391 - 2);
               byte[] recoveredValue393 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue388), (int)(recoveredValue392));
               byte[] recoveredValue394 = recoveredValue393;
               int recoveredValue395 = recoveredValue388.length;
               int recoveredValue396 = (recoveredValue395 - 2);
               byte recoveredValue397 = recoveredValue394[0];
               recoveredValue388[recoveredValue396] = recoveredValue397;
               int recoveredValue398 = recoveredValue388.length;
               int recoveredValue399 = (recoveredValue398 - 1);
               byte recoveredValue400 = recoveredValue394[1];
               recoveredValue388[recoveredValue399] = recoveredValue400;
               com.spire.presentation.packages.sprkfm recoveredValue401 = ((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_;
               boolean recoveredValue402 = ((java.lang.Object)(recoveredValue401) instanceof com.spire.presentation.packages.sprwem);
               if ((recoveredValue402 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprkfm recoveredValue406 = new com.spire.presentation.packages.sprkfm((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue363), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue388));
                  com.spire.presentation.packages.sprkfm recoveredValue407 = recoveredValue406;
                  com.spire.presentation.packages.spriyg recoveredValue410 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue407), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                  return (com.spire.presentation.packages.spriyg)(recoveredValue410);
               } else {
                  com.spire.presentation.packages.sprwem recoveredValue414 = new com.spire.presentation.packages.sprwem((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u201D_))).spr_u2504__u2326_())), (int)(recoveredValue12), (int)(recoveredValue363), (com.spire.presentation.packages.sprpik)((com.spire.presentation.packages.sprpik)(recoveredValue11)), (byte[])((byte[])(recoveredValue10)), (byte[])(recoveredValue388));
                  com.spire.presentation.packages.sprwem recoveredValue415 = recoveredValue414;
                  com.spire.presentation.packages.spriyg recoveredValue418 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue415), (com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.spriyg)(arg0)).spr_u2031_)));
                  return (com.spire.presentation.packages.spriyg)(recoveredValue418);
               }
            }
         }
      }
   }

   /** @deprecated */
   public static spriyg spr_u222E__u232C_/* $VF was: spr∮⌬ */(InputStream inputstream, sprrd sprrd, sprrk sprrk) throws IOException, sprtqg {
      return new sprpnk(null).spr_u257B__u2440_/* $VF was: spr╻⑀ */(inputstream, sprrd, sprrk);
   }

   public Iterator<sprnvg> spr_u250F__u232C_/* $VF was: spr┏⌬ */() {
      return this.spr_u2031_.spr_u250F__u232C_/* $VF was: spr┏⌬ */();
   }

      public spriyg(com.spire.presentation.packages.sprmah arg0, com.spire.presentation.packages.sprvbh arg1, com.spire.presentation.packages.sprsm arg2, com.spire.presentation.packages.sprysg arg3) throws com.spire.presentation.packages.sprtqg {
      this((com.spire.presentation.packages.sprmah)(arg0), (com.spire.presentation.packages.sprvbh)(arg1), (com.spire.presentation.packages.sprsm)(arg2), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprysg)(arg3));
      return;
   }


   public int spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u201D_.spr_u2502__u2500_/* $VF was: spr│─ */();
   }

   public com.spire.presentation.packages.sprmah spr_u2013__u232C_(com.spire.presentation.packages.sprgwg arg0) throws com.spire.presentation.packages.sprtqg {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spriyg)(this)).spr_u222B__u232C_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return (com.spire.presentation.packages.sprmah)(null);
      }
      com.spire.presentation.packages.sprkfm recoveredValue1 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
      com.spire.presentation.packages.sprifm recoveredValue2 = ((com.spire.presentation.packages.sprkfm)(recoveredValue1)).spr_u2504__u2326_();
      com.spire.presentation.packages.sprifm recoveredValue3 = recoveredValue2;
      try {
         byte[] recoveredValue4 = this.spr_u258A__u232C_((com.spire.presentation.packages.sprgwg)(arg0));
         byte[] recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprmam recoveredValue9 = new com.spire.presentation.packages.sprmam((java.io.InputStream)((new java.io.ByteArrayInputStream((byte[])(recoveredValue5)))));
         com.spire.presentation.packages.sprmam recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((com.spire.presentation.packages.sprifm)(recoveredValue3)).spr_u250F_();
         switch (recoveredValue11) {
            case 1: case 2: case 3: {
            com.spire.presentation.packages.sprhbm recoveredValue13 = new com.spire.presentation.packages.sprhbm((com.spire.presentation.packages.sprmam)(recoveredValue10));
            com.spire.presentation.packages.sprhbm recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprmah recoveredValue17 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)(recoveredValue14));
            return (com.spire.presentation.packages.sprmah)(recoveredValue17);
            }
            case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 21: case 23: case 24: default: {
            com.spire.presentation.packages.sprtqg recoveredValue21 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("h}v}rds3mf\u007f\u007ftp=xxj=rqtratgu~=vsprfsgxaxw"))))));
            throw recoveredValue21;
            }
            case 16: case 20: {
            com.spire.presentation.packages.sprlam recoveredValue23 = new com.spire.presentation.packages.sprlam((com.spire.presentation.packages.sprmam)(recoveredValue10));
            com.spire.presentation.packages.sprlam recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprmah recoveredValue27 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)(recoveredValue24));
            return (com.spire.presentation.packages.sprmah)(recoveredValue27);
            }
            case 17: {
            com.spire.presentation.packages.sproyl recoveredValue29 = new com.spire.presentation.packages.sproyl((com.spire.presentation.packages.sprmam)(recoveredValue10));
            com.spire.presentation.packages.sproyl recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprmah recoveredValue33 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)(recoveredValue30));
            return (com.spire.presentation.packages.sprmah)(recoveredValue33);
            }
            case 18: case 19: {
            com.spire.presentation.packages.sprgcm recoveredValue35 = new com.spire.presentation.packages.sprgcm((com.spire.presentation.packages.sprmam)(recoveredValue10));
            com.spire.presentation.packages.sprgcm recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.sprmah recoveredValue39 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)(recoveredValue36));
            return (com.spire.presentation.packages.sprmah)(recoveredValue39);
            }
            case 22: {
            com.spire.presentation.packages.spragm recoveredValue41 = new com.spire.presentation.packages.spragm((com.spire.presentation.packages.sprmam)(recoveredValue10));
            com.spire.presentation.packages.spragm recoveredValue42 = recoveredValue41;
            com.spire.presentation.packages.sprmah recoveredValue45 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)(recoveredValue42));
            return (com.spire.presentation.packages.sprmah)(recoveredValue45);
            }
            case 25: {
            com.spire.presentation.packages.sprmah recoveredValue50 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)((new com.spire.presentation.packages.sprqgm((com.spire.presentation.packages.sprmam)(recoveredValue10)))));
            return (com.spire.presentation.packages.sprmah)(recoveredValue50);
            }
            case 26: {
            com.spire.presentation.packages.sprmah recoveredValue55 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)((new com.spire.presentation.packages.sprxgm((com.spire.presentation.packages.sprmam)(recoveredValue10)))));
            return (com.spire.presentation.packages.sprmah)(recoveredValue55);
            }
            case 27: {
            com.spire.presentation.packages.sprmah recoveredValue60 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)((new com.spire.presentation.packages.spricm((com.spire.presentation.packages.sprmam)(recoveredValue10)))));
            return (com.spire.presentation.packages.sprmah)(recoveredValue60);
            }
            case 28: {
            com.spire.presentation.packages.sprmah recoveredValue65 = new com.spire.presentation.packages.sprmah((long)((((com.spire.presentation.packages.spriyg)(this)).spr_u2595__u2013_())), (com.spire.presentation.packages.sprifm)(recoveredValue3), (com.spire.presentation.packages.sprar)((new com.spire.presentation.packages.sprvjm((com.spire.presentation.packages.sprmam)(recoveredValue10)))));
            return (com.spire.presentation.packages.sprmah)(recoveredValue65);
            }
         }
      } catch (com.spire.presentation.packages.sprtqg recoveredValue66) {
         throw recoveredValue66;
      } catch (java.lang.Exception recoveredValue67) {
         com.spire.presentation.packages.sprtqg recoveredValue71 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("\u0007q!l2}+f,)!f,z6{7j6`,nbb'p"))))), (java.lang.Exception)(recoveredValue67));
         throw recoveredValue71;
      }
   }

      public spriyg(com.spire.presentation.packages.sprcrg arg0, com.spire.presentation.packages.sprcrg arg1, com.spire.presentation.packages.sprsm arg2, com.spire.presentation.packages.sprhzg arg3, com.spire.presentation.packages.sprhzg arg4, com.spire.presentation.packages.sprtm arg5, com.spire.presentation.packages.sprysg arg6) throws com.spire.presentation.packages.sprtqg {
      super();
      com.spire.presentation.packages.sprssg recoveredValue1 = new com.spire.presentation.packages.sprssg((com.spire.presentation.packages.sprtm)(arg5));
      com.spire.presentation.packages.sprssg recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmah recoveredValue3 = ((com.spire.presentation.packages.sprcrg)(arg0)).spr_u25D1__u2042_();
      ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u251C__u232B_((int)(24), (com.spire.presentation.packages.sprmah)(recoveredValue3));
      com.spire.presentation.packages.sprvbh recoveredValue4 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprvbh)(recoveredValue4)).spr_u3004__u232C_();
      if ((recoveredValue5 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2511__u232C_((com.spire.presentation.packages.sprhzg)(arg3));
         ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2555__u232C_((com.spire.presentation.packages.sprhzg)(arg4));
         java.util.ArrayList recoveredValue7 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprvbh recoveredValue9 = ((com.spire.presentation.packages.sprcrg)(arg0)).spr_u2157_();
         com.spire.presentation.packages.sprvbh recoveredValue10 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
         com.spire.presentation.packages.sprzyg recoveredValue11 = ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u25A8__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue9), (com.spire.presentation.packages.sprvbh)(recoveredValue10));
         boolean recoveredValue12 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue11));
         com.spire.presentation.packages.sprvbh recoveredValue15 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_())), (com.spire.presentation.packages.sprmhm)(null), (java.util.List)(recoveredValue8));
         com.spire.presentation.packages.sprvbh recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprpam recoveredValue22 = new com.spire.presentation.packages.sprpam((int)((((com.spire.presentation.packages.sprvbh)(recoveredValue16)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprvbh)(recoveredValue16)).spr_u232D__u232C_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprvbh)(recoveredValue16)).spr_u21A0_))).spr_u2447_())));
         ((com.spire.presentation.packages.sprvbh)(recoveredValue16)).spr_u21A0_ = recoveredValue22;
         this.spr_u2031_ = recoveredValue16;
         com.spire.presentation.packages.sprmah recoveredValue23 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
         com.spire.presentation.packages.sprvbh recoveredValue24 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
         com.spire.presentation.packages.sprkfm recoveredValue25 = com.spire.presentation.packages.spriyg.spr_u2557__u232C_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprmah)(recoveredValue23), (com.spire.presentation.packages.sprvbh)(recoveredValue24), (com.spire.presentation.packages.sprysg)(arg6), (com.spire.presentation.packages.sprsm)(arg2));
         this.spr_u201D_ = recoveredValue25;
         return;
      } else {
         if (arg3 != null) {
            boolean recoveredValue26 = ((com.spire.presentation.packages.sprhzg)(arg3)).spr_u2444__u232C_((int)(32));
            if (!((recoveredValue26 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.sprtqg recoveredValue30 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("`ttszst=`hqvvd3ovlftax`=vpqxwyvy3MAT^\\ADXXJBQT]YZST=`ttsrifov"))))));
               throw recoveredValue30;
            }
            ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2511__u232C_((com.spire.presentation.packages.sprhzg)(arg3));
            ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2555__u232C_((com.spire.presentation.packages.sprhzg)(arg4));
            java.util.ArrayList recoveredValue32 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue33 = recoveredValue32;
            com.spire.presentation.packages.sprvbh recoveredValue34 = ((com.spire.presentation.packages.sprcrg)(arg0)).spr_u2157_();
            com.spire.presentation.packages.sprvbh recoveredValue35 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
            com.spire.presentation.packages.sprzyg recoveredValue36 = ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u25A8__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue34), (com.spire.presentation.packages.sprvbh)(recoveredValue35));
            boolean recoveredValue37 = ((java.util.List)(recoveredValue32)).add((java.lang.Object)(recoveredValue36));
            com.spire.presentation.packages.sprvbh recoveredValue40 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_())), (com.spire.presentation.packages.sprmhm)(null), (java.util.List)(recoveredValue33));
            com.spire.presentation.packages.sprvbh recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprpam recoveredValue47 = new com.spire.presentation.packages.sprpam((int)((((com.spire.presentation.packages.sprvbh)(recoveredValue41)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprvbh)(recoveredValue41)).spr_u232D__u232C_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprvbh)(recoveredValue41)).spr_u21A0_))).spr_u2447_())));
            ((com.spire.presentation.packages.sprvbh)(recoveredValue41)).spr_u21A0_ = recoveredValue47;
            this.spr_u2031_ = recoveredValue41;
            com.spire.presentation.packages.sprmah recoveredValue48 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
            com.spire.presentation.packages.sprvbh recoveredValue49 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
            com.spire.presentation.packages.sprkfm recoveredValue50 = com.spire.presentation.packages.spriyg.spr_u2557__u232C_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprmah)(recoveredValue48), (com.spire.presentation.packages.sprvbh)(recoveredValue49), (com.spire.presentation.packages.sprysg)(arg6), (com.spire.presentation.packages.sprsm)(arg2));
            this.spr_u201D_ = recoveredValue50;
            return;
         } else {
            com.spire.presentation.packages.sprssg recoveredValue52 = new com.spire.presentation.packages.sprssg((com.spire.presentation.packages.sprtm)(arg5));
            com.spire.presentation.packages.sprssg recoveredValue53 = recoveredValue52;
            com.spire.presentation.packages.sprmah recoveredValue54 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
            ((com.spire.presentation.packages.sprssg)(recoveredValue52)).spr_u251C__u232B_((int)(25), (com.spire.presentation.packages.sprmah)(recoveredValue54));
            com.spire.presentation.packages.sprsxg recoveredValue56 = new com.spire.presentation.packages.sprsxg();
            com.spire.presentation.packages.sprsxg recoveredValue57 = recoveredValue56;
            com.spire.presentation.packages.sprhzg recoveredValue69;
            tryExitrecoveredValue58: {
      try {
               com.spire.presentation.packages.sprvbh recoveredValue59 = ((com.spire.presentation.packages.sprcrg)(arg0)).spr_u2157_();
               com.spire.presentation.packages.sprvbh recoveredValue60 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
               com.spire.presentation.packages.sprzyg recoveredValue61 = ((com.spire.presentation.packages.sprssg)(recoveredValue53)).spr_u25A8__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue59), (com.spire.presentation.packages.sprvbh)(recoveredValue60));
               ((com.spire.presentation.packages.sprsxg)(recoveredValue57)).spr_u25CF__u232C_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprzyg)(recoveredValue61));
               com.spire.presentation.packages.sprhzg recoveredValue62 = ((com.spire.presentation.packages.sprsxg)(recoveredValue57)).spr_u2023_();
               com.spire.presentation.packages.sprhzg recoveredValue63 = recoveredValue62;
               recoveredValue69 = (com.spire.presentation.packages.sprhzg)(recoveredValue63);
               break tryExitrecoveredValue58;
            } catch (java.io.IOException recoveredValue65) {
               com.spire.presentation.packages.sprtqg recoveredValue68 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.io.IOException)(recoveredValue65)).getMessage())), (java.lang.Exception)(recoveredValue65));
               throw recoveredValue68;
            }
            }
            ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2511__u232C_((com.spire.presentation.packages.sprhzg)(recoveredValue69));
            ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u2555__u232C_((com.spire.presentation.packages.sprhzg)(arg4));
            java.util.ArrayList recoveredValue71 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue72 = recoveredValue71;
            com.spire.presentation.packages.sprvbh recoveredValue73 = ((com.spire.presentation.packages.sprcrg)(arg0)).spr_u2157_();
            com.spire.presentation.packages.sprvbh recoveredValue74 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
            com.spire.presentation.packages.sprzyg recoveredValue75 = ((com.spire.presentation.packages.sprssg)(recoveredValue2)).spr_u25A8__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue73), (com.spire.presentation.packages.sprvbh)(recoveredValue74));
            boolean recoveredValue76 = ((java.util.List)(recoveredValue71)).add((java.lang.Object)(recoveredValue75));
            com.spire.presentation.packages.sprvbh recoveredValue79 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)((((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_())), (com.spire.presentation.packages.sprmhm)(null), (java.util.List)(recoveredValue72));
            com.spire.presentation.packages.sprvbh recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.sprpam recoveredValue86 = new com.spire.presentation.packages.sprpam((int)((((com.spire.presentation.packages.sprvbh)(recoveredValue80)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprvbh)(recoveredValue80)).spr_u232D__u232C_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprvbh)(recoveredValue80)).spr_u21A0_))).spr_u2447_())));
            ((com.spire.presentation.packages.sprvbh)(recoveredValue80)).spr_u21A0_ = recoveredValue86;
            this.spr_u2031_ = recoveredValue80;
            com.spire.presentation.packages.sprmah recoveredValue87 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
            com.spire.presentation.packages.sprvbh recoveredValue88 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
            com.spire.presentation.packages.sprkfm recoveredValue89 = com.spire.presentation.packages.spriyg.spr_u2557__u232C_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprmah)(recoveredValue87), (com.spire.presentation.packages.sprvbh)(recoveredValue88), (com.spire.presentation.packages.sprysg)(arg6), (com.spire.presentation.packages.sprsm)(arg2));
            this.spr_u201D_ = recoveredValue89;
            return;
         }
      }
   }


   public boolean spr_u25D0__u232C_/* $VF was: spr◐⌬ */() {
      return this.spr_u2031_.spr_u25D0__u232C_/* $VF was: spr◐⌬ */();
   }

      public spriyg(com.spire.presentation.packages.sprcrg arg0, com.spire.presentation.packages.sprcrg arg1, com.spire.presentation.packages.sprsm arg2, com.spire.presentation.packages.sprtm arg3, com.spire.presentation.packages.sprysg arg4) throws com.spire.presentation.packages.sprtqg {
      this((com.spire.presentation.packages.sprcrg)(arg0), (com.spire.presentation.packages.sprcrg)(arg1), (com.spire.presentation.packages.sprsm)(arg2), (com.spire.presentation.packages.sprhzg)(null), (com.spire.presentation.packages.sprhzg)(null), (com.spire.presentation.packages.sprtm)(arg3), (com.spire.presentation.packages.sprysg)(arg4));
      return;
   }


   private static sprkfm spr_u2557__u232C_(boolean arg0, sprmah arg1, sprvbh arg2, sprysg arg3, sprsm arg4) throws sprtqg {
      sprklk var5;
      if ((var5 = (sprklk)arg1.spr_u2586__u2326_()) == null) {
         if (arg0) {
            byte[] var17 = new byte[0];
            boolean var18 = true;
            return new sprkfm(arg2.spr_u21A0_, 0, (sprpik)null, (byte[])null, var17);
         } else {
            byte[] var10006 = new byte[0];
            boolean var10008 = true;
            return new sprwem(arg2.spr_u21A0_, 0, (sprpik)null, (byte[])null, var10006);
         }
      } else {
         try {
            ByteArrayOutputStream var6 = new ByteArrayOutputStream();
            sprjah var7 = new sprjah(var6);
            var7.spr_u2154__u232B_(var5);
            byte[] var8 = var6.toByteArray();
            int var9 = arg3 != null ? arg3.spr_u250F_() : 0;
            if (var9 != 0) {
               var7.write(spr_u2508__u232C_(arg4, var8, var8.length));
               var8 = var6.toByteArray();
               byte[] var10 = arg3.spr_u251B__u232B_(var8, 0, var8.length);
               byte[] var11 = arg3.spr_u2508__u2326_();
               sprpik var12 = arg3.spr_u3181__u2326_();
               short var13;
               boolean var10000;
               if (arg4 != null) {
                  if (arg4.spr_u250F_() != 2) {
                     throw new sprtqg(sprjgba.spr_u2156__u201C_("r}qj=@UR,3nfmcraivy3{|o3vvd3~{xpv`h~=p|\u007f~fqrizr}n="));
                  }

                  var13 = 254;
                  var10000 = (boolean)arg0;
               } else {
                  var13 = 255;
                  var10000 = (boolean)arg0;
               }

               return (sprkfm)(var10000 ? new sprkfm(arg2.spr_u21A0_, var9, var13, var12, var11, var10) : new sprwem(arg2.spr_u21A0_, var9, var13, var12, var11, var10));
            } else {
               var7.write(spr_u2508__u232C_((sprsm)null, var8, var8.length));
               return (sprkfm)(arg0 ? new sprkfm(arg2.spr_u21A0_, var9, (sprpik)null, (byte[])null, var6.toByteArray()) : new sprwem(arg2.spr_u21A0_, var9, (sprpik)null, (byte[])null, var6.toByteArray()));
            }
         } catch (sprtqg var14) {
            throw var14;
         } catch (Exception var15) {
            throw new sprtqg(sprivy.spr_u2156__u201C_("\u0007q!l2}+f,)'g!{;y6`,nbb'p"), var15);
         }
      }
   }

   private static byte[] spr_u2508__u232C_(sprsm arg0, byte[] arg1, int arg2) throws sprtqg {
      if (arg0 != null) {
         OutputStream var6 = arg0.spr_u233C_();

         try {
            var6.write(arg1, 0, arg2);
            var6.close();
         } catch (Exception var5) {
            throw new sprtqg((new StringBuilder()).insert(0, sprivy.spr_u2156__u201C_("!a'j)z7dbm+n'z6)!h.j7e#}+f,)$h+e'mx)")).append(var5.getMessage()).toString(), var5);
         }

         return arg0.spr_u2525_();
      } else {
         int var3 = 0;

         int var4;
         for(int var10000 = var4 = 0; var10000 != arg2; var10000 = var4) {
            byte var10001 = arg1[var4];
            ++var4;
            var3 += var10001 & 255;
         }

         byte[] var8 = new byte[2];
         boolean var10002 = true;
         byte[] var7 = var8;
         var7[0] = (byte)(var3 >> 8);
         var7[1] = (byte)var3;
         return var7;
      }
   }

   private static com.spire.presentation.packages.sprvbh spr_u2159__u232C_(boolean arg0, com.spire.presentation.packages.sprvbh arg1) {
      com.spire.presentation.packages.sprifm recoveredValue0 = ((com.spire.presentation.packages.sprvbh)(arg1)).spr_u21A0_;
      com.spire.presentation.packages.sprifm recoveredValue1 = recoveredValue0;
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprvbh recoveredValue3 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)(arg1));
         com.spire.presentation.packages.sprvbh recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprpam recoveredValue9 = new com.spire.presentation.packages.sprpam((int)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u215E__u21A0_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_())));
         ((com.spire.presentation.packages.sprvbh)(recoveredValue3)).spr_u21A0_ = recoveredValue9;
         return (com.spire.presentation.packages.sprvbh)(recoveredValue3);
      } else {
         boolean recoveredValue10 = ((com.spire.presentation.packages.sprvbh)(arg1)).spr_u3004__u232C_();
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvbh recoveredValue12 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)(arg1));
            com.spire.presentation.packages.sprvbh recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprifm recoveredValue18 = new com.spire.presentation.packages.sprifm((int)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u215E__u21A0_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_())));
            ((com.spire.presentation.packages.sprvbh)(recoveredValue13)).spr_u21A0_ = recoveredValue18;
            return (com.spire.presentation.packages.sprvbh)(recoveredValue13);
         } else {
            int recoveredValue19 = ((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_();
            if (recoveredValue19 != 1) {
               com.spire.presentation.packages.sprvbh recoveredValue21 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)(arg1));
               com.spire.presentation.packages.sprvbh recoveredValue22 = recoveredValue21;
               com.spire.presentation.packages.sprpam recoveredValue27 = new com.spire.presentation.packages.sprpam((int)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u215E__u21A0_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_())));
               ((com.spire.presentation.packages.sprvbh)(recoveredValue21)).spr_u21A0_ = recoveredValue27;
               return (com.spire.presentation.packages.sprvbh)(recoveredValue21);
            } else {
               com.spire.presentation.packages.sprvbh recoveredValue29 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprvbh)(arg1));
               com.spire.presentation.packages.sprvbh recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprifm recoveredValue35 = new com.spire.presentation.packages.sprifm((int)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u250F_())), (java.util.Date)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u215E__u21A0_())), (com.spire.presentation.packages.sprar)((((com.spire.presentation.packages.sprifm)(recoveredValue1)).spr_u2447_())));
               ((com.spire.presentation.packages.sprvbh)(recoveredValue30)).spr_u21A0_ = recoveredValue35;
               return (com.spire.presentation.packages.sprvbh)(recoveredValue30);
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprvbh spr_u3180__u232B_(int arg0, com.spire.presentation.packages.sprcrg arg1, java.lang.String arg2, com.spire.presentation.packages.sprhzg arg3, com.spire.presentation.packages.sprhzg arg4, com.spire.presentation.packages.sprtm arg5) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprssg recoveredValue15;
      tryExitrecoveredValue0: {
try {
         com.spire.presentation.packages.sprssg recoveredValue2 = new com.spire.presentation.packages.sprssg((com.spire.presentation.packages.sprtm)(arg5));
         com.spire.presentation.packages.sprssg recoveredValue3 = recoveredValue2;
         recoveredValue15 = (com.spire.presentation.packages.sprssg)(recoveredValue3);
         break tryExitrecoveredValue0;
      } catch (java.lang.Exception recoveredValue5) {
         com.spire.presentation.packages.sprtqg recoveredValue14 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!{'h6`,nbz+n,h6|0lbn'g'{#}-{x)"))))))))).append((java.lang.Object)(recoveredValue5))))).toString())), (java.lang.Exception)(recoveredValue5));
         throw recoveredValue14;
      }
      }
      com.spire.presentation.packages.sprmah recoveredValue16 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u25D1__u2042_();
      ((com.spire.presentation.packages.sprssg)(recoveredValue15)).spr_u251C__u232B_((int)(arg0), (com.spire.presentation.packages.sprmah)(recoveredValue16));
      ((com.spire.presentation.packages.sprssg)(recoveredValue15)).spr_u2511__u232C_((com.spire.presentation.packages.sprhzg)(arg3));
      ((com.spire.presentation.packages.sprssg)(recoveredValue15)).spr_u2555__u232C_((com.spire.presentation.packages.sprhzg)(arg4));
      try {
         com.spire.presentation.packages.sprvbh recoveredValue17 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
         com.spire.presentation.packages.sprzyg recoveredValue18 = ((com.spire.presentation.packages.sprssg)(recoveredValue15)).spr_u233E__u232C_((java.lang.String)(arg2), (com.spire.presentation.packages.sprvbh)(recoveredValue17));
         com.spire.presentation.packages.sprzyg recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprvbh recoveredValue20 = ((com.spire.presentation.packages.sprcrg)(arg1)).spr_u2157_();
         com.spire.presentation.packages.sprvbh recoveredValue21 = com.spire.presentation.packages.sprvbh.spr_u258A__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue20), (java.lang.String)(arg2), (com.spire.presentation.packages.sprzyg)(recoveredValue19));
         return (com.spire.presentation.packages.sprvbh)(recoveredValue21);
      } catch (java.lang.Exception recoveredValue22) {
         com.spire.presentation.packages.sprtqg recoveredValue31 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("vepxcizr}=wrzst=pxaiz{z~rizr}'3"))))))))).append((java.lang.Object)(recoveredValue22))))).toString())), (java.lang.Exception)(recoveredValue22));
         throw recoveredValue31;
      }
   }

   private byte[] spr_u258A__u232C_(com.spire.presentation.packages.sprgwg arg0) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprkfm recoveredValue0 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprkfm)(recoveredValue0)).spr_u215E__u246B_();
      byte[] recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      com.spire.presentation.packages.sprkfm recoveredValue4 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprkfm)(recoveredValue4)).spr_u2502__u2500_();
      if (recoveredValue5 == 0) {
         byte[] recoveredValue6 = recoveredValue2;
         return (byte[])(recoveredValue6);
      } else {
         try {
            com.spire.presentation.packages.sprkfm recoveredValue7 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
            com.spire.presentation.packages.sprifm recoveredValue8 = ((com.spire.presentation.packages.sprkfm)(recoveredValue7)).spr_u2504__u2326_();
            int recoveredValue9 = ((com.spire.presentation.packages.sprifm)(recoveredValue8)).spr_u201D_();
            if (recoveredValue9 != 4) {
               com.spire.presentation.packages.sprkfm recoveredValue10 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               int recoveredValue11 = ((com.spire.presentation.packages.sprkfm)(recoveredValue10)).spr_u2502__u2500_();
               com.spire.presentation.packages.sprkfm recoveredValue12 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               com.spire.presentation.packages.sprpik recoveredValue13 = ((com.spire.presentation.packages.sprkfm)(recoveredValue12)).spr_u3181__u2326_();
               byte[] recoveredValue14 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u201D__u232B_((int)(recoveredValue11), (com.spire.presentation.packages.sprpik)(recoveredValue13));
               byte[] recoveredValue15 = recoveredValue14;
               int recoveredValue16 = recoveredValue2.length;
               byte[] recoveredValue17 = new byte[recoveredValue16];
               byte[] recoveredValue18 = recoveredValue17;
               com.spire.presentation.packages.sprkfm recoveredValue19 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               byte[] recoveredValue20 = ((com.spire.presentation.packages.sprkfm)(recoveredValue19)).spr_u252A_();
               int recoveredValue21 = recoveredValue20.length;
               byte[] recoveredValue22 = new byte[recoveredValue21];
               byte[] recoveredValue23 = recoveredValue22;
               com.spire.presentation.packages.sprkfm recoveredValue24 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               byte[] recoveredValue25 = ((com.spire.presentation.packages.sprkfm)(recoveredValue24)).spr_u252A_();
               int recoveredValue26 = recoveredValue23.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue25), (int)(0), (java.lang.Object)(recoveredValue23), (int)(0), (int)(recoveredValue26));
               int recoveredValue27 = 0;
               int recoveredValue28 = 0;
               int recoveredValue29 = (int)(recoveredValue27);
               int recoveredValue30 = (int)(recoveredValue28);
               int recoveredValue31 = (int)(0);
               looprecoveredValue32: while (true) {
                  if (recoveredValue31 == 4) {
                     byte recoveredValue33 = recoveredValue2[recoveredValue29];
                     recoveredValue18[recoveredValue29] = recoveredValue33;
                     int recoveredValue34 = (recoveredValue29 + 1);
                     int recoveredValue35 = (recoveredValue29 + 1);
                     byte recoveredValue36 = recoveredValue2[recoveredValue35];
                     recoveredValue18[recoveredValue34] = recoveredValue36;
                     byte recoveredValue37 = recoveredValue2[recoveredValue29];
                     int recoveredValue38 = (recoveredValue37 << 8);
                     int recoveredValue39 = (recoveredValue38 & 65280);
                     int recoveredValue40 = (recoveredValue29 + 1);
                     byte recoveredValue41 = recoveredValue2[recoveredValue40];
                     int recoveredValue42 = (recoveredValue41 & 255);
                     int recoveredValue43 = (recoveredValue39 | recoveredValue42);
                     int recoveredValue44 = recoveredValue43;
                     int recoveredValue45 = 0;
                     int recoveredValue46 = 0;
                     int recoveredValue47 = (int)(recoveredValue45);
                     int recoveredValue48 = (int)(recoveredValue46);
                     int recoveredValue49 = (int)(0);
                     looprecoveredValue50: while (true) {
                        int recoveredValue51 = recoveredValue18.length;
                        int recoveredValue52 = (recoveredValue51 - 2);
                        if (recoveredValue49 >= recoveredValue52) {
                           int recoveredValue53 = (recoveredValue47 & 65535);
                           int recoveredValue54 = recoveredValue53;
                           if (!(recoveredValue53 == recoveredValue44)) {
                              com.spire.presentation.packages.sprtqg recoveredValue69 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("~{xpv`h~=~t`pripu)=c|`ncua|`x3jar}z?=vecxpivy3"))))))))).append((java.lang.String)((java.lang.Integer.toHexString((int)(recoveredValue44)))))))).append((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)((")$f7g&)"))))))))).append((java.lang.String)((java.lang.Integer.toHexString((int)(recoveredValue54)))))))).toString())));
                              throw recoveredValue69;
                           }
                           return (byte[])(recoveredValue18);
                        } else {
                           byte recoveredValue70 = recoveredValue18[recoveredValue48];
                           int recoveredValue71 = recoveredValue48 + (1);
                           int recoveredValue72 = (recoveredValue70 & 255);
                           int recoveredValue73 = (recoveredValue47 + recoveredValue72);
                           int recoveredValue74 = recoveredValue73;
                           int recoveredValue75 = (int)(recoveredValue74);
                           int recoveredValue76 = (int)(recoveredValue71);
                           int recoveredValue77 = (int)(recoveredValue71);
                           recoveredValue47 = recoveredValue75;
                           recoveredValue48 = recoveredValue76;
                           recoveredValue49 = recoveredValue77;
                           continue looprecoveredValue50;
                        }
                     }
                  } else {
                     byte recoveredValue78 = recoveredValue2[recoveredValue29];
                     int recoveredValue79 = (recoveredValue78 & 255);
                     int recoveredValue80 = (recoveredValue79 << 8);
                     int recoveredValue81 = (recoveredValue29 + 1);
                     byte recoveredValue82 = recoveredValue2[recoveredValue81];
                     int recoveredValue83 = (recoveredValue82 & 255);
                     int recoveredValue84 = (recoveredValue80 | recoveredValue83);
                     int recoveredValue85 = (recoveredValue84 + 7);
                     int recoveredValue86 = (recoveredValue85 / 8);
                     int recoveredValue87 = recoveredValue86;
                     byte recoveredValue88 = recoveredValue2[recoveredValue29];
                     recoveredValue18[recoveredValue29] = recoveredValue88;
                     int recoveredValue89 = (recoveredValue29 + 1);
                     int recoveredValue90 = (recoveredValue29 + 1);
                     byte recoveredValue91 = recoveredValue2[recoveredValue90];
                     recoveredValue18[recoveredValue89] = recoveredValue91;
                     int recoveredValue92 = recoveredValue2.length;
                     int recoveredValue93 = (recoveredValue29 + 2);
                     int recoveredValue94 = (recoveredValue92 - recoveredValue93);
                     if (!(recoveredValue87 <= recoveredValue94)) {
                        com.spire.presentation.packages.sprtqg recoveredValue98 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("-|6)-ob{#g%lbl,j\u000el,)$f7g&)+gbl,j\u0006h6h"))))));
                        throw recoveredValue98;
                     }
                     com.spire.presentation.packages.sprkfm recoveredValue99 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
                     int recoveredValue100 = ((com.spire.presentation.packages.sprkfm)(recoveredValue99)).spr_u2502__u2500_();
                     int recoveredValue101 = (recoveredValue29 + 2);
                     byte[] recoveredValue102 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u2120__u2326_((int)(recoveredValue100), (byte[])(recoveredValue15), (byte[])(recoveredValue23), (byte[])(recoveredValue2), (int)(recoveredValue101), (int)(recoveredValue87));
                     byte[] recoveredValue103 = recoveredValue102;
                     int recoveredValue104 = (recoveredValue29 + 2);
                     int recoveredValue105 = recoveredValue103.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue102), (int)(0), (java.lang.Object)(recoveredValue18), (int)(recoveredValue104), (int)(recoveredValue105));
                     int recoveredValue106 = (2 + recoveredValue87);
                     int recoveredValue107 = (recoveredValue29 + recoveredValue106);
                     int recoveredValue108 = recoveredValue107;
                     if (recoveredValue30 == 3) {
                        int recoveredValue109 = recoveredValue30 + (1);
                        int recoveredValue110 = (int)(recoveredValue108);
                        int recoveredValue111 = (int)(recoveredValue109);
                        int recoveredValue112 = (int)(recoveredValue109);
                        recoveredValue29 = recoveredValue110;
                        recoveredValue30 = recoveredValue111;
                        recoveredValue31 = recoveredValue112;
                        continue looprecoveredValue32;
                     } else {
                        int recoveredValue113 = recoveredValue23.length;
                        int recoveredValue114 = (recoveredValue108 - recoveredValue113);
                        int recoveredValue115 = recoveredValue23.length;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(recoveredValue114), (java.lang.Object)(recoveredValue23), (int)(0), (int)(recoveredValue115));
                        int recoveredValue116 = recoveredValue30 + (1);
                        int recoveredValue117 = (int)(recoveredValue108);
                        int recoveredValue118 = (int)(recoveredValue116);
                        int recoveredValue119 = (int)(recoveredValue116);
                        recoveredValue29 = recoveredValue117;
                        recoveredValue30 = recoveredValue118;
                        recoveredValue31 = recoveredValue119;
                        continue looprecoveredValue32;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprkfm recoveredValue120 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               int recoveredValue121 = ((com.spire.presentation.packages.sprkfm)(recoveredValue120)).spr_u2502__u2500_();
               com.spire.presentation.packages.sprkfm recoveredValue122 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               com.spire.presentation.packages.sprpik recoveredValue123 = ((com.spire.presentation.packages.sprkfm)(recoveredValue122)).spr_u3181__u2326_();
               byte[] recoveredValue124 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u201D__u232B_((int)(recoveredValue121), (com.spire.presentation.packages.sprpik)(recoveredValue123));
               byte[] recoveredValue125 = recoveredValue124;
               com.spire.presentation.packages.sprkfm recoveredValue126 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               int recoveredValue127 = ((com.spire.presentation.packages.sprkfm)(recoveredValue126)).spr_u2502__u2500_();
               com.spire.presentation.packages.sprkfm recoveredValue128 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               byte[] recoveredValue129 = ((com.spire.presentation.packages.sprkfm)(recoveredValue128)).spr_u252A_();
               int recoveredValue130 = recoveredValue2.length;
               byte[] recoveredValue131 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u2120__u2326_((int)(recoveredValue127), (byte[])(recoveredValue125), (byte[])(recoveredValue129), (byte[])(recoveredValue2), (int)(0), (int)(recoveredValue130));
               byte[] recoveredValue132 = recoveredValue131;
               com.spire.presentation.packages.sprkfm recoveredValue133 = ((com.spire.presentation.packages.spriyg)(this)).spr_u201D_;
               int recoveredValue134 = ((com.spire.presentation.packages.sprkfm)(recoveredValue133)).spr_u21AE__u232C_();
               if (recoveredValue134 != 254) {
                  int recoveredValue135 = 0;
                  if (recoveredValue135 == 0) {
                     if (recoveredValue135 == 0) {
                        int recoveredValue136 = recoveredValue132.length;
                        int recoveredValue137 = (recoveredValue136 - 2);
                        byte[] recoveredValue138 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue132), (int)(recoveredValue137));
                        byte[] recoveredValue139 = recoveredValue138;
                        int recoveredValue140 = recoveredValue138.length;
                        int recoveredValue141 = recoveredValue132.length;
                        int recoveredValue142 = recoveredValue139.length;
                        int recoveredValue143 = (recoveredValue141 - recoveredValue142);
                        boolean recoveredValue144 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue140), (byte[])(recoveredValue139), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue143));
                        if (!((recoveredValue144 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue157 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue139.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue157;
                        }
                        return (byte[])(recoveredValue132);
                     } else {
                        int recoveredValue158 = recoveredValue132.length;
                        int recoveredValue159 = (recoveredValue158 - 20);
                        byte[] recoveredValue160 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue132), (int)(recoveredValue159));
                        byte[] recoveredValue161 = recoveredValue160;
                        int recoveredValue162 = recoveredValue160.length;
                        int recoveredValue163 = recoveredValue132.length;
                        int recoveredValue164 = recoveredValue161.length;
                        int recoveredValue165 = (recoveredValue163 - recoveredValue164);
                        boolean recoveredValue166 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue162), (byte[])(recoveredValue161), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue165));
                        if (!((recoveredValue166 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue179 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue161.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue179;
                        }
                        return (byte[])(recoveredValue132);
                     }
                  } else {
                     com.spire.presentation.packages.sprsm recoveredValue180 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u232B__u232B_((int)(2));
                     if (recoveredValue135 == 0) {
                        int recoveredValue181 = recoveredValue132.length;
                        int recoveredValue182 = (recoveredValue181 - 2);
                        byte[] recoveredValue183 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(recoveredValue180), (byte[])(recoveredValue132), (int)(recoveredValue182));
                        byte[] recoveredValue184 = recoveredValue183;
                        int recoveredValue185 = recoveredValue183.length;
                        int recoveredValue186 = recoveredValue132.length;
                        int recoveredValue187 = recoveredValue184.length;
                        int recoveredValue188 = (recoveredValue186 - recoveredValue187);
                        boolean recoveredValue189 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue185), (byte[])(recoveredValue184), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue188));
                        if (!((recoveredValue189 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue202 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue184.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue202;
                        }
                        return (byte[])(recoveredValue132);
                     } else {
                        int recoveredValue203 = recoveredValue132.length;
                        int recoveredValue204 = (recoveredValue203 - 20);
                        byte[] recoveredValue205 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(recoveredValue180), (byte[])(recoveredValue132), (int)(recoveredValue204));
                        byte[] recoveredValue206 = recoveredValue205;
                        int recoveredValue207 = recoveredValue205.length;
                        int recoveredValue208 = recoveredValue132.length;
                        int recoveredValue209 = recoveredValue206.length;
                        int recoveredValue210 = (recoveredValue208 - recoveredValue209);
                        boolean recoveredValue211 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue207), (byte[])(recoveredValue206), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue210));
                        if (!((recoveredValue211 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue224 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue206.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue224;
                        }
                        return (byte[])(recoveredValue132);
                     }
                  }
               } else {
                  int recoveredValue225 = 1;
                  if (recoveredValue225 == 0) {
                     if (recoveredValue225 == 0) {
                        int recoveredValue226 = recoveredValue132.length;
                        int recoveredValue227 = (recoveredValue226 - 2);
                        byte[] recoveredValue228 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue132), (int)(recoveredValue227));
                        byte[] recoveredValue229 = recoveredValue228;
                        int recoveredValue230 = recoveredValue228.length;
                        int recoveredValue231 = recoveredValue132.length;
                        int recoveredValue232 = recoveredValue229.length;
                        int recoveredValue233 = (recoveredValue231 - recoveredValue232);
                        boolean recoveredValue234 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue230), (byte[])(recoveredValue229), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue233));
                        if (!((recoveredValue234 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue247 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue229.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue247;
                        }
                        return (byte[])(recoveredValue132);
                     } else {
                        int recoveredValue248 = recoveredValue132.length;
                        int recoveredValue249 = (recoveredValue248 - 20);
                        byte[] recoveredValue250 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(null), (byte[])(recoveredValue132), (int)(recoveredValue249));
                        byte[] recoveredValue251 = recoveredValue250;
                        int recoveredValue252 = recoveredValue250.length;
                        int recoveredValue253 = recoveredValue132.length;
                        int recoveredValue254 = recoveredValue251.length;
                        int recoveredValue255 = (recoveredValue253 - recoveredValue254);
                        boolean recoveredValue256 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue252), (byte[])(recoveredValue251), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue255));
                        if (!((recoveredValue256 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue269 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue251.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue269;
                        }
                        return (byte[])(recoveredValue132);
                     }
                  } else {
                     com.spire.presentation.packages.sprsm recoveredValue270 = ((com.spire.presentation.packages.sprgwg)(arg0)).spr_u232B__u232B_((int)(2));
                     if (recoveredValue225 == 0) {
                        int recoveredValue271 = recoveredValue132.length;
                        int recoveredValue272 = (recoveredValue271 - 2);
                        byte[] recoveredValue273 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(recoveredValue270), (byte[])(recoveredValue132), (int)(recoveredValue272));
                        byte[] recoveredValue274 = recoveredValue273;
                        int recoveredValue275 = recoveredValue273.length;
                        int recoveredValue276 = recoveredValue132.length;
                        int recoveredValue277 = recoveredValue274.length;
                        int recoveredValue278 = (recoveredValue276 - recoveredValue277);
                        boolean recoveredValue279 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue275), (byte[])(recoveredValue274), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue278));
                        if (!((recoveredValue279 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue292 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue274.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue292;
                        }
                        return (byte[])(recoveredValue132);
                     } else {
                        int recoveredValue293 = recoveredValue132.length;
                        int recoveredValue294 = (recoveredValue293 - 20);
                        byte[] recoveredValue295 = com.spire.presentation.packages.spriyg.spr_u2508__u232C_((com.spire.presentation.packages.sprsm)(recoveredValue270), (byte[])(recoveredValue132), (int)(recoveredValue294));
                        byte[] recoveredValue296 = recoveredValue295;
                        int recoveredValue297 = recoveredValue295.length;
                        int recoveredValue298 = recoveredValue132.length;
                        int recoveredValue299 = recoveredValue296.length;
                        int recoveredValue300 = (recoveredValue298 - recoveredValue299);
                        boolean recoveredValue301 = com.spire.presentation.packages.sproze.spr_u224C__u222D_((int)(recoveredValue297), (byte[])(recoveredValue296), (int)(0), (byte[])(recoveredValue132), (int)(recoveredValue300));
                        if (!((recoveredValue301 ? 1 : 0) != 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue314 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprivy.spr_u2156__u201C_((java.lang.String)(("!a'j)z7dbd+z/h6j*)#}b`,)!a'j)z7dbf$)"))))))))).append((int)((recoveredValue296.length)))))).append((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("=qdgx`"))))))))).toString())));
                           throw recoveredValue314;
                        }
                        return (byte[])(recoveredValue132);
                     }
                  }
               }
            }
         } catch (com.spire.presentation.packages.sprtqg recoveredValue315) {
            throw recoveredValue315;
         } catch (java.lang.Exception recoveredValue316) {
            com.spire.presentation.packages.sprtqg recoveredValue320 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprjgba.spr_u2156__u201C_((java.lang.String)(("Xk~vmgt|s3yv~adcizst=xxj"))))), (java.lang.Exception)(recoveredValue316));
            throw recoveredValue320;
         }
      }
   }
}
