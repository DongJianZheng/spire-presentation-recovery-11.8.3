package com.spire.presentation.packages;

public class sprvgfa extends sprshfa {
   private int[] spr_u00AE_;
   private int[] spr_u00A9_;
   private static final int spr_u2019_ = 16;
   private static final int spr_u00B6_ = 32768;
   private int[] spr_u203C_;
   private final sprfkfa spr_u201D_ ;
   private int[] spr_u2031_;

      public sprvgfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      com.spire.presentation.packages.sprfkfa recoveredValue1 = com.spire.presentation.packages.spriifa.spr_u2520__u00B6__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2533__u2019__uFEFF__u2014_();
      return;
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, int arg3, int arg4, byte[] arg5, int arg6, int arg7) {
      com.spire.presentation.packages.sprfkfa recoveredValue0 = ((com.spire.presentation.packages.sprvgfa)(this)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfkfa)(recoveredValue0)).spr_u258F__u00B6__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfkfa recoveredValue3 = ((com.spire.presentation.packages.sprvgfa)(this)).spr_u201D_;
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
                  int recoveredValue36 = recoveredValue19 + (1);
                  byte recoveredValue37 = com.spire.presentation.packages.sprgcfa.spr_u2046__u201C__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  arg5[recoveredValue19] = recoveredValue37;
                  int recoveredValue38 = recoveredValue36 + (1);
                  byte recoveredValue39 = com.spire.presentation.packages.sprgcfa.spr_u25A1__u2019__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  arg5[recoveredValue36] = recoveredValue39;
                  int recoveredValue40 = recoveredValue38 + (1);
                  byte recoveredValue41 = com.spire.presentation.packages.sprgcfa.spr_u25CF__u2019__uFEFF__u2014_((byte)(recoveredValue28), (byte)(recoveredValue31), (byte)(recoveredValue34));
                  arg5[recoveredValue38] = recoveredValue41;
                  int recoveredValue42 = recoveredValue40 + (1);
                  int recoveredValue43 = recoveredValue21 + (1);
                  arg5[recoveredValue40] = (byte)(-1);
                  int recoveredValue44 = (int)(recoveredValue42);
                  int recoveredValue45 = (int)(recoveredValue35);
                  int recoveredValue46 = (int)(recoveredValue43);
                  int recoveredValue47 = (int)(recoveredValue43);
                  recoveredValue19 = recoveredValue44;
                  recoveredValue20 = recoveredValue45;
                  recoveredValue21 = recoveredValue46;
                  recoveredValue22 = recoveredValue47;
                  continue looprecoveredValue23;
               }
            }
         }
      }
   }


   private /* synthetic */ void spr_u2533__u2019__uFEFF__u2014_() {
        sprvgfa sprvgfa2 = this;
        sprvgfa sprvgfa3 = this;
        sprvgfa3.spr_u00AE_ = new int[256];
        sprvgfa3.spr_u203C_ = new int[256];
        sprvgfa2.spr_u00A9_ = new int[256];
        sprvgfa2.spr_u2031_ = new int[256];
        int n = 0;
        int n2 = -128;
        int n3 = n;
        while (n3 < 255) {
            sprvgfa sprvgfa4 = this;
            sprvgfa4.spr_u00AE_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprvgfa.spr_u3180__u2019__uFEFF__u2014_(1.402) * n2 + 32768, 16);
            sprvgfa4.spr_u203C_[n] = sprogfa.spr_u201D__u00B6__uFEFF__u2014_(sprvgfa.spr_u3180__u2019__uFEFF__u2014_(1.772) * n2 + 32768, 16);
            sprvgfa4.spr_u00A9_[n] = -sprvgfa.spr_u3180__u2019__uFEFF__u2014_(0.71414) * n2;
            sprvgfa4.spr_u2031_[n++] = -sprvgfa.spr_u3180__u2019__uFEFF__u2014_(0.34414) * n2 + 32768;
            ++n2;
            n3 = n;
        }
    }


   private static /* synthetic */ int spr_u3180__u2019__uFEFF__u2014_(double value) {
      return (int)(value * 65536.0 + 0.5);
   }
}
