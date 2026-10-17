package com.spire.presentation.packages;

public class sprquca extends sprleda {
   public void spr_u215E__u215B_/* $VF was: spr⅞⅛ */(sprycda sprycda, char i) {
      this.spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda, (char)i);
   }

   @Override
   public int spr_u224C__u2019_/* $VF was: spr≌’ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      this.spr_u222F__u215C_/* $VF was: spr∯⅜ */(abyte, i, j, achar, k);
      if (j == 0) {
         return 0;
      }

      sprycda sprycdax;
      sprycda sprycdax__local16_15 = sprycdax = this.spr_u258C__u215B_/* $VF was: spr▌⅛ */(abyte, i, j, achar, k, (boolean)l);

      while (sprycdax__local16_15.spr_u2018_ < sprycdax__local16_15.spr_u203C_) {
         sprycdax__local16_15 = sprycdax__local16_15;
         this.spr_u25CF__u215B_/* $VF was: spr●⅛ */(sprycdax__local16_15);
      }

      return sprycdax__local16_15.spr_u2020_ - k > 1 && j % (sprycdax__local16_15.spr_u2020_ - k) != 0 ? 0 : sprycdax__local16_15.spr_u2020_ - k;
   }

   @Override
   public int spr_u2525__u215B_/* $VF was: spr┥⅛ */(int[] aint) {
      int i = aint[0];
      int j = aint[1];
      return this.spr_u2031_ ? (char)(i << 8 | j) : (char)(j << 8 | i);
   }

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      int l;
      return (l = j + this.spr_u203C_.size()) % 2 == 0 ? l / 2 : l / 2 + 1;
   }

   @Override
   public void spr_u2532__u215C_(com.spire.presentation.packages.sprycda arg0, int arg1) {
      char recoveredValue0 = (char)(arg1);
      char recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = com.spire.presentation.packages.sprmbka.spr_u2109__u252A_((char)(recoveredValue0));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprquca)(this)).spr_u215E__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue1));
         return;
      } else {
         this.spr_u25A4__u215B_((com.spire.presentation.packages.sprycda)(arg0), (char)(recoveredValue1));
         return;
      }
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0019U\u0005b\u000fT\u000eU"),
            sproxn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\u001e\u001d\\\u001d\u0014\u0014\u0010\u0007\u0018\u0005\u0014S\u001f\u0006\u001c\u0011\u0014\u0001Q\u0001\u0014\u0002\u0004\u001a\u0003\u0016\u0015]"
            )
         );
      } else {
         return (int)((i >> 1) + (i & 1) + 1L);
      }
   }

   public sprquca(boolean i, sprukha sprukha) {
      super((boolean)i, sprukha);
   }

   @Override
   public int[] spr_u2122__u215B_/* $VF was: spr™⅛ */(sprycda sprycda) {
      int i = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int j = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = i;
      aint[1] = j;
      return aint;
   }

   @Override
   public boolean spr_u251D__u215C_/* $VF was: spr┝⅜ */(sprycda sprycda) {
      return sprycda.spr_u2018_ < sprycda.spr_u203C_ - 1;
   }

   private void spr_u222F__u215C_(byte[] arg0, int arg1, int arg2, char[] arg3, int arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("C\u0019U\u0005R"))))));
         throw recoveredValue3;
      }
      if (!(arg3 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("\u0010\u0019\u0012\u0003\u0000"))))));
         throw recoveredValue7;
      }
      if (arg1 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue13 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("C\u0019U\u0005h\u000eE\u0005Y"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
         throw recoveredValue13;
      } else {
         int recoveredValue14 = arg0.length;
         if (!(arg1 <= recoveredValue14)) {
            com.spire.presentation.packages.sprawja recoveredValue20 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("C\u0019U\u0005h\u000eE\u0005Y"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
            throw recoveredValue20;
         }
         if (arg2 < 0) {
            com.spire.presentation.packages.sprawja recoveredValue26 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("C\u0019U\u0005b\u000fT\u000eU"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
            throw recoveredValue26;
         } else {
            int recoveredValue27 = arg0.length;
            int recoveredValue28 = (recoveredValue27 - arg1);
            if (!(arg2 <= recoveredValue28)) {
               com.spire.presentation.packages.sprawja recoveredValue34 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("C\u0019U\u0005b\u000fT\u000eU"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
               throw recoveredValue34;
            }
            if (arg4 < 0) {
               com.spire.presentation.packages.sprawja recoveredValue40 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("B\b@\u0012h\u000eE\u0005Y"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
               throw recoveredValue40;
            } else {
               int recoveredValue41 = arg3.length;
               if (!(arg4 <= recoveredValue41)) {
                  com.spire.presentation.packages.sprawja recoveredValue47 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprciaa.spr_u2156__u201C_((java.lang.String)(("B\b@\u0012h\u000eE\u0005Y"))))), (java.lang.String)((com.spire.presentation.packages.sproxn.spr_u2156__u201C_((java.lang.String)(("0\u0001\u0016!\u0010\u001d\u0016\u0016.2\u0003\u0001\u0010\n"))))));
                  throw recoveredValue47;
               }
               return;
            }
         }
      }
   }

   private void spr_u25A4__u215B_(com.spire.presentation.packages.sprycda arg0, char arg1) {
      char recoveredValue0 = arg1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
      int recoveredValue2 = (recoveredValue1 - 2);
      int recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
      byte recoveredValue5 = recoveredValue4[recoveredValue3];
      byte recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
      int recoveredValue8 = (recoveredValue3 + 1);
      byte recoveredValue9 = recoveredValue7[recoveredValue8];
      byte recoveredValue10 = recoveredValue9;
      byte[] recoveredValue11 = new byte[2];
      recoveredValue11[0] = recoveredValue6;
      recoveredValue11[1] = recoveredValue10;
      byte[] recoveredValue12 = recoveredValue11;
      boolean recoveredValue13 = java.lang.Character.isHighSurrogate((char)(recoveredValue0));
      if ((recoveredValue13 ? 1 : 0) != 0) {
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprquca)(this)).spr_u251D__u215C_((com.spire.presentation.packages.sprycda)(arg0));
         if ((recoveredValue14 ? 1 : 0) != 0) {
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
            byte recoveredValue17 = recoveredValue15[recoveredValue16];
            int recoveredValue18 = (recoveredValue17 & 255);
            int recoveredValue19 = recoveredValue18;
            byte[] recoveredValue20 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2026_;
            int recoveredValue21 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
            int recoveredValue22 = (recoveredValue21 + 1);
            byte recoveredValue23 = recoveredValue20[recoveredValue22];
            int recoveredValue24 = (recoveredValue23 & 255);
            int recoveredValue25 = recoveredValue24;
            char recoveredValue26 = this.spr_u3004__u215B_((int)(recoveredValue19), (int)(recoveredValue25));
            char recoveredValue27 = recoveredValue26;
            boolean recoveredValue28 = java.lang.Character.isLowSurrogate((char)(recoveredValue26));
            if ((recoveredValue28 ? 1 : 0) != 0) {
               char[] recoveredValue29 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2031_;
               int recoveredValue30 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2020_;
               int recoveredValue31 = (recoveredValue30 + 1);
               ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2020_ = recoveredValue31;
               recoveredValue29[recoveredValue30] = recoveredValue0;
               char[] recoveredValue32 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2031_;
               int recoveredValue33 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2020_;
               int recoveredValue34 = (recoveredValue33 + 1);
               ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2020_ = recoveredValue34;
               recoveredValue32[recoveredValue33] = recoveredValue27;
               int recoveredValue35 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_;
               int recoveredValue36 = (recoveredValue35 + 2);
               ((com.spire.presentation.packages.sprycda)(arg0)).spr_u2018_ = recoveredValue36;
               return;
            } else {
               ((com.spire.presentation.packages.sprquca)(this)).spr_u2517__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(recoveredValue12), (int)(recoveredValue3));
               return;
            }
         } else {
            this.spr_u252B__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(recoveredValue12), (int)(recoveredValue3));
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprquca)(this)).spr_u2517__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(recoveredValue12), (int)(recoveredValue3));
         return;
      }
   }

   private void spr_u252B__u215C_(com.spire.presentation.packages.sprycda arg0, byte[] arg1, int arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprycda)(arg0)).spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprlwca)(this)).spr_u203C_;
         byte recoveredValue2 = arg1[0];
         java.lang.Byte recoveredValue3 = java.lang.Byte.valueOf((byte)(recoveredValue2));
         boolean recoveredValue4 = ((java.util.List)(recoveredValue1)).add((java.lang.Object)(recoveredValue3));
         java.util.List recoveredValue5 = ((com.spire.presentation.packages.sprlwca)(this)).spr_u203C_;
         byte recoveredValue6 = arg1[1];
         java.lang.Byte recoveredValue7 = java.lang.Byte.valueOf((byte)(recoveredValue6));
         boolean recoveredValue8 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue7));
         return;
      } else {
         ((com.spire.presentation.packages.sprquca)(this)).spr_u2517__u215C_((com.spire.presentation.packages.sprycda)(arg0), (byte[])(arg1), (int)(arg2));
         return;
      }
   }

   private char spr_u3004__u215B_(int arg0, int arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprleda)(this)).spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = (arg1 << 8);
         int recoveredValue2 = (recoveredValue1 | arg0);
         char recoveredValue3 = (char)(recoveredValue2);
         return (char)(recoveredValue3);
      } else {
         int recoveredValue4 = (arg0 << 8);
         int recoveredValue5 = (recoveredValue4 | arg1);
         char recoveredValue6 = (char)(recoveredValue5);
         return (char)(recoveredValue6);
      }
   }
}
