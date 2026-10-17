package com.spire.presentation.packages;

public class sprxbfa extends sprshfa {
   private static final int spr_uFE3B_ = 16;
   private int[] spr_u203B_;
   private final sprfkfa spr_u00A7_ ;
   private static final int spr_u2046_ = 3;
   private int[] spr_u00A9_;
   private static final int spr_u2019_ = 31;
   private static final int spr_u00B6_ = 32768;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

      public sprxbfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u00A7_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, int arg3, int arg4, byte[] arg5, int arg6, int arg7) {
      com.spire.presentation.packages.sprfkfa recoveredValue0 = ((com.spire.presentation.packages.sprxbfa)(this)).spr_u00A7_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfkfa)(recoveredValue0)).spr_u258F__u00B6__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfkfa recoveredValue3 = ((com.spire.presentation.packages.sprxbfa)(this)).spr_u00A7_;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprfkfa)(recoveredValue3)).spr_u3004__u2557_();
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= arg4) {
            return;
         } else {
            int recoveredValue10 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u00A9_;
            int recoveredValue11 = (recoveredValue10 * recoveredValue7);
            int recoveredValue12 = (arg1 + recoveredValue11);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue7 * arg7);
            int recoveredValue15 = (recoveredValue14 + arg6);
            int recoveredValue16 = recoveredValue15;
            int recoveredValue17 = recoveredValue13;
            int recoveredValue18 = 0;
            int recoveredValue19 = (int)(recoveredValue16);
            int recoveredValue20 = (int)(recoveredValue17);
            int recoveredValue21 = (int)(recoveredValue18);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               if (recoveredValue22 >= arg3) {
                  int recoveredValue24 = recoveredValue7 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue7 = recoveredValue25;
                  recoveredValue8 = recoveredValue26;
                  continue looprecoveredValue9;
               } else {
                  byte recoveredValue27 = arg0[recoveredValue20];
                  byte recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = recoveredValue20 + (1);
                  byte recoveredValue30 = arg0[recoveredValue29];
                  byte recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = recoveredValue29 + (1);
                  byte recoveredValue33 = arg0[recoveredValue32];
                  byte recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = recoveredValue32 + (1);
                  byte recoveredValue36 = com.spire.presentation.packages.sprgcfa.spr_u25CF__u2019__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  byte recoveredValue37 = recoveredValue36;
                  byte recoveredValue38 = com.spire.presentation.packages.sprgcfa.spr_u25A1__u2019__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  byte recoveredValue39 = recoveredValue38;
                  byte recoveredValue40 = com.spire.presentation.packages.sprgcfa.spr_u2046__u201C__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  byte recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = (recoveredValue41 & 255);
                  double recoveredValue43 = (double)(recoveredValue42);
                  double recoveredValue44 = (recoveredValue43 / 8.225806451612904D);
                  double recoveredValue45 = (recoveredValue44 + 0.5D);
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = (31 & recoveredValue46);
                  int recoveredValue48 = (recoveredValue39 & 255);
                  double recoveredValue49 = (double)(recoveredValue48);
                  double recoveredValue50 = (recoveredValue49 / 8.225806451612904D);
                  double recoveredValue51 = (recoveredValue50 + 0.5D);
                  int recoveredValue52 = (int)(recoveredValue51);
                  int recoveredValue53 = (recoveredValue52 << 5);
                  int recoveredValue54 = (31 & recoveredValue53);
                  int recoveredValue55 = (recoveredValue47 | recoveredValue54);
                  int recoveredValue56 = (recoveredValue37 & 255);
                  double recoveredValue57 = (double)(recoveredValue56);
                  double recoveredValue58 = (recoveredValue57 / 8.225806451612904D);
                  double recoveredValue59 = (recoveredValue58 + 0.5D);
                  int recoveredValue60 = (int)(recoveredValue59);
                  int recoveredValue61 = (recoveredValue60 << 10);
                  int recoveredValue62 = (31 & recoveredValue61);
                  int recoveredValue63 = (recoveredValue55 | recoveredValue62);
                  int recoveredValue64 = recoveredValue63;
                  int recoveredValue65 = (recoveredValue64 & 255);
                  int recoveredValue66 = recoveredValue19 + (1);
                  byte recoveredValue67 = (byte)(recoveredValue65);
                  arg5[recoveredValue19] = recoveredValue67;
                  int recoveredValue68 = (recoveredValue64 & 65280);
                  int recoveredValue69 = recoveredValue66 + (1);
                  int recoveredValue70 = (recoveredValue68 >> 8);
                  byte recoveredValue71 = (byte)(recoveredValue70);
                  int recoveredValue72 = recoveredValue21 + (1);
                  arg5[recoveredValue66] = recoveredValue71;
                  int recoveredValue73 = (int)(recoveredValue69);
                  int recoveredValue74 = (int)(recoveredValue35);
                  int recoveredValue75 = (int)(recoveredValue72);
                  int recoveredValue76 = (int)(recoveredValue72);
                  recoveredValue19 = recoveredValue73;
                  recoveredValue20 = recoveredValue74;
                  recoveredValue21 = recoveredValue75;
                  recoveredValue22 = recoveredValue76;
                  continue looprecoveredValue23;
               }
            }
         }
      }
   }


   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprxbfa sprxbfa2 = this;
        sprxbfa sprxbfa3 = this;
        sprxbfa3.spr_u2031_ = new int[256];
        sprxbfa3.spr_u00A9_ = new int[256];
        sprxbfa2.spr_u203B_ = new int[256];
        sprxbfa2.spr_u201D_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprxbfa sprxbfa4 = this;
            sprxbfa4.spr_u2031_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprxbfa.spr_u253A__u00B6__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprxbfa4.spr_u00A9_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprxbfa.spr_u253A__u00B6__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprxbfa4.spr_u203B_[n] = -sprxbfa.spr_u253A__u00B6__uFEFF__u2014_(0.71414) * n2;
            sprxbfa4.spr_u201D_[n++] = -sprxbfa.spr_u253A__u00B6__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u253A__u00B6__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
