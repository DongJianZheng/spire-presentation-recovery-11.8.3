package com.spire.presentation.packages;

public abstract class sprxye {
   public short[] spr_u201D_;
   public sprtff spr_u2031_;

   public void spr_u21A0__u222E_/* $VF was: spr↠∮ */(sprxye sprxye) {
      int i = this.spr_u201D_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u201D_[j] = (short)spr_u2525__u222E_/* $VF was: spr┥∮ */(sprxye.spr_u201D_[j] & 65535, this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */());
         short short1 = (short)(this.spr_u201D_[j] >>> this.spr_u2031_.spr_u2026__u222E_/* $VF was: spr…∮ */() - 1);
         short[] ashort = this.spr_u201D_;
         int l = j;
         short short2 = (short)(this.spr_u201D_[j] + (short1 << 1 - (this.spr_u2031_.spr_u2026__u222E_/* $VF was: spr…∮ */() & 1)));
         j++;
         ashort[l] = short2;
      }

      this.spr_u233C__u222E_/* $VF was: spr⌼∮ */();
   }

      public void spr_u201D__u222E_(com.spire.presentation.packages.sprxye arg0, com.spire.presentation.packages.sprxye arg1) {
      ((com.spire.presentation.packages.sprxye)(this)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg0), (com.spire.presentation.packages.sprxye)(arg1));
      ((com.spire.presentation.packages.sprxye)(this)).spr_u233C__u222E_();
      return;
   }


   public void spr_u2518__u222E_/* $VF was: spr┘∮ */() {
      int i = this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */();

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         short short1 = (short)(this.spr_u201D_[j] - this.spr_u201D_[i - 1]);
         j++;
         this.spr_u201D_[l] = short1;
      }
   }

   public void spr_u2535__u222D_/* $VF was: spr┵∭ */(byte[] abyte) {
      int i = this.spr_u201D_.length;

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5; i1 = j) {
         byte b0 = abyte[j];
         this.spr_u201D_[5 * j + 0] = b0;
         this.spr_u201D_[5 * j + 1] = (short)((b0 & 255) * 171 >>> 9);
         this.spr_u201D_[5 * j + 2] = (short)((b0 & 255) * 57 >>> 9);
         this.spr_u201D_[5 * j + 3] = (short)((b0 & 255) * 19 >>> 9);
         int j1 = 5 * j + 4;
         short short1 = (short)((b0 & 255) * 203 >>> 14);
         j++;
         this.spr_u201D_[j1] = short1;
      }

      if (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() > this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5 * 5) {
         byte b1 = abyte[j = this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5];
         int k = 0;

         while (5 * j + k < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */()) {
            this.spr_u201D_[5 * j + k] = b1;
            int l = (b1 & 255) * 171;
            k++;
            b1 = (byte)(l >> 9);
         }
      }

      this.spr_u201D_[i - 1] = 0;
      this.spr_u233C__u222E_/* $VF was: spr⌼∮ */();
   }

   public void spr_u233C__u222E_/* $VF was: spr⌼∮ */() {
      int i = this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */();

      int j;
      for (int k = j = 0; k < i; k = j) {
         short[] ashort = this.spr_u201D_;
         int l = j;
         short short1 = spr_u25A0__u222E_/* $VF was: spr■∮ */((short)(this.spr_u201D_[j] + 2 * this.spr_u201D_[i - 1]));
         j++;
         ashort[l] = short1;
      }
   }

   public void spr_u2542__u222E_/* $VF was: spr╂∮ */(sprxye sprxye, sprxye sprxye2, sprxye sprxye3, sprxye sprxye4, sprxye sprxye5) {
      int i = this.spr_u201D_.length;
      int i5 = 0;
      sprxye.spr_u201D_[0] = 1;

      for (int j = 0; i5 < i; i5 = j) {
         sprxye.spr_u201D_[j++] = 1;
      }

      int l;
      for (int i1 = l = 0; i1 < i - 1; i1 = l) {
         int i3 = i - 2 - l;
         short short12 = (short)((sprxye.spr_u201D_[l] ^ sprxye.spr_u201D_[i - 1]) & 1);
         l++;
         sprxye.spr_u201D_[i3] = short12;
      }

      sprxye.spr_u201D_[i - 1] = 0;
      short short1 = 1;

      int k;
      for (int j1 = k = 0; j1 < 2 * (i - 1) - 1; j1 = k) {
         for (int k1 = l = i - 1; k1 > 0; k1 = l) {
            int j3 = l;
            short short6 = sprxye.spr_u201D_[l - 1];
            l--;
            sprxye.spr_u201D_[j3] = short6;
         }

         sprxye.spr_u201D_[0] = 0;
         short short2 = (short)(sprxye.spr_u201D_[0] & sprxye.spr_u201D_[0]);
         short short3;
         short short5;
         short1 = (short)(
            (short5 = (short)(short1 ^ (short3 = spr_u2155__u222D_/* $VF was: spr⅕∭ */((short)(-short1), (short)(-sprxye.spr_u201D_[0]))) & (short1 ^ -short1))) + 1
         );

         for (int l1 = l = 0; l1 < i; l1 = l) {
            short short4 = (short)(short3 & (sprxye.spr_u201D_[l] ^ sprxye.spr_u201D_[l]));
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            short4 = (short)(short3 & (sprxye.spr_u201D_[l] ^ sprxye.spr_u201D_[l]));
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            int k3 = l;
            short short7 = (short)(sprxye.spr_u201D_[l] ^ short4);
            l++;
            sprxye.spr_u201D_[k3] = short7;
         }

         for (int i2 = l = 0; i2 < i; i2 = l) {
            int l3 = l;
            short short8 = (short)(sprxye.spr_u201D_[l] ^ short2 & sprxye.spr_u201D_[l]);
            l++;
            sprxye.spr_u201D_[l3] = short8;
         }

         for (int j2 = l = 0; j2 < i; j2 = l) {
            int i4 = l;
            short short9 = (short)(sprxye.spr_u201D_[l] ^ short2 & sprxye.spr_u201D_[l]);
            l++;
            sprxye.spr_u201D_[i4] = short9;
         }

         for (int k2 = l = 0; k2 < i - 1; k2 = l) {
            int j4 = l;
            short short10 = sprxye.spr_u201D_[l + 1];
            l++;
            sprxye.spr_u201D_[j4] = short10;
         }

         int k4 = i - 1;
         k++;
         sprxye.spr_u201D_[k4] = 0;
      }

      for (int l2 = l = 0; l2 < i - 1; l2 = l) {
         int j5 = i - 2;
         int l4 = l;
         short short11 = sprxye.spr_u201D_[j5 - l];
         l++;
         this.spr_u201D_[l4] = short11;
      }

      this.spr_u201D_[i - 1] = 0;
   }

   public abstract void spr_u258D__u222E_/* $VF was: spr▍∮ */(sprxye sprxye);

   public abstract byte[] spr_u2500__u222E_/* $VF was: spr─∮ */(int i);

   public void spr_u222F__u222E_/* $VF was: spr∯∮ */() {
      int i = this.spr_u201D_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         short[] ashort = this.spr_u201D_;
         short short1 = this.spr_u201D_[j];
         int l = j;
         short1 = (short)(short1 | -(this.spr_u201D_[j] >>> 1) & this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */() - 1);
         j++;
         ashort[l] = short1;
      }
   }

      public void spr_u21C7__u222E_(com.spire.presentation.packages.sprxye arg0, com.spire.presentation.packages.sprxye arg1) {
      ((com.spire.presentation.packages.sprxye)(this)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg0), (com.spire.presentation.packages.sprxye)(arg1));
      ((com.spire.presentation.packages.sprxye)(this)).spr_u2518__u222E_();
      return;
   }


   public abstract void spr_u2031__u222E_/* $VF was: spr‱∮ */(byte[] abyte);

   public sprxye(sprtff sprtff) {
      short[] ashort = new short[sprtff.spr_u2509__u222E_/* $VF was: spr┉∮ */()];
      boolean flag = true;
      this.spr_u201D_ = ashort;
      this.spr_u2031_ = sprtff;
   }

      public void spr_u252D__u222D_(com.spire.presentation.packages.sprxye arg0, com.spire.presentation.packages.sprxye arg1) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return;
         } else {
            short[] recoveredValue7 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
            recoveredValue7[recoveredValue4] = (short)(0);
            int recoveredValue8 = 1;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(1);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = (recoveredValue2 - recoveredValue4);
               if (recoveredValue10 >= recoveredValue12) {
                  int recoveredValue13 = 0;
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(0);
                  looprecoveredValue16: while (true) {
                     int recoveredValue17 = (recoveredValue4 + 1);
                     if (recoveredValue15 >= recoveredValue17) {
                        int recoveredValue18 = recoveredValue4 + (1);
                        int recoveredValue19 = (int)(recoveredValue18);
                        int recoveredValue20 = (int)(recoveredValue18);
                        recoveredValue4 = recoveredValue19;
                        recoveredValue5 = recoveredValue20;
                        continue looprecoveredValue6;
                     } else {
                        short[] recoveredValue21 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
                        short recoveredValue22 = recoveredValue21[recoveredValue4];
                        short[] recoveredValue23 = ((com.spire.presentation.packages.sprxye)(arg0)).spr_u201D_;
                        int recoveredValue24 = (recoveredValue4 - recoveredValue14);
                        short recoveredValue25 = recoveredValue23[recoveredValue24];
                        short[] recoveredValue26 = ((com.spire.presentation.packages.sprxye)(arg1)).spr_u201D_;
                        short recoveredValue27 = recoveredValue26[recoveredValue14];
                        int recoveredValue28 = (recoveredValue25 * recoveredValue27);
                        int recoveredValue29 = (recoveredValue22 + recoveredValue28);
                        short recoveredValue30 = (short)(recoveredValue29);
                        int recoveredValue31 = recoveredValue14 + (1);
                        recoveredValue21[recoveredValue4] = recoveredValue30;
                        int recoveredValue32 = (int)(recoveredValue31);
                        int recoveredValue33 = (int)(recoveredValue31);
                        recoveredValue14 = recoveredValue32;
                        recoveredValue15 = recoveredValue33;
                        continue looprecoveredValue16;
                     }
                  }
               } else {
                  short[] recoveredValue34 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
                  short recoveredValue35 = recoveredValue34[recoveredValue4];
                  short[] recoveredValue36 = ((com.spire.presentation.packages.sprxye)(arg0)).spr_u201D_;
                  int recoveredValue37 = (recoveredValue4 + recoveredValue9);
                  short recoveredValue38 = recoveredValue36[recoveredValue37];
                  short[] recoveredValue39 = ((com.spire.presentation.packages.sprxye)(arg1)).spr_u201D_;
                  int recoveredValue40 = (recoveredValue2 - recoveredValue9);
                  short recoveredValue41 = recoveredValue39[recoveredValue40];
                  int recoveredValue42 = (recoveredValue38 * recoveredValue41);
                  int recoveredValue43 = (recoveredValue35 + recoveredValue42);
                  short recoveredValue44 = (short)(recoveredValue43);
                  int recoveredValue45 = recoveredValue9 + (1);
                  recoveredValue34[recoveredValue4] = recoveredValue44;
                  int recoveredValue46 = (int)(recoveredValue45);
                  int recoveredValue47 = (int)(recoveredValue45);
                  recoveredValue9 = recoveredValue46;
                  recoveredValue10 = recoveredValue47;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }


   public void spr_u2449__u222E_/* $VF was: spr⑉∮ */() {
      int i = this.spr_u201D_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         this.spr_u201D_[j] = (short)spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[j] & 65535, this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */());
         short[] ashort = this.spr_u201D_;
         int l = j;
         short short1 = (short)(3 & (this.spr_u201D_[j] ^ this.spr_u201D_[j] >>> this.spr_u2031_.spr_u2026__u222E_/* $VF was: spr…∮ */() - 1));
         j++;
         ashort[l] = short1;
      }
   }

   public byte[] spr_u215F__u222D_/* $VF was: spr⅟∭ */(int i) {
      return this.spr_u2500__u222E_/* $VF was: spr─∮ */(i);
   }

   public static short spr_u2155__u222D_/* $VF was: spr⅕∭ */(short i, short j) {
      return (short)((i & j) >>> 15);
   }

   public static byte spr_u253A__u222D_/* $VF was: spr┺∭ */(byte i) {
      return (byte)((i & 0xFF) % 3);
   }

   public byte[] spr_u2504__u222E_/* $VF was: spr┄∮ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      for (int l = j = 0; l < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5; l = j) {
         byte b0 = (byte)(this.spr_u201D_[5 * j + 4] & 0xFF);
         b0 = (byte)(3 * b0 + this.spr_u201D_[5 * j + 3] & 0xFF);
         b0 = (byte)(3 * b0 + this.spr_u201D_[5 * j + 2] & 0xFF);
         b0 = (byte)(3 * b0 + this.spr_u201D_[5 * j + 1] & 0xFF);
         b0 = (byte)(3 * b0 + this.spr_u201D_[5 * j + 0] & 0xFF);
         abyte[j++] = b0;
      }

      if (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() > this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5 * 5) {
         j = this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 5;
         byte b1 = 0;

         int k;
         for (int i1 = k = this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() - 5 * j - 1; i1 >= 0; i1 = k) {
            int j1 = 3 * b1 + this.spr_u201D_[5 * j + k];
            k--;
            b1 = (byte)(j1 & 0xFF);
         }

         abyte[j] = b1;
      }

      return abyte;
   }

   public abstract void spr_u3027__u222D_/* $VF was: spr〧∭ */(sprxye sprxye);

   public abstract void spr_u2527__u222D_/* $VF was: spr┧∭ */(sprxye sprxye);

   public abstract void spr_u2502__u222E_/* $VF was: spr│∮ */(sprxye sprxye);

   public static int spr_u2525__u222E_/* $VF was: spr┥∮ */(int i, int j) {
      return i % j;
   }

   public void spr_u322E__u20DE__u222D_/* $VF was: spr㈮⃞∭ */(byte[] abyte) {
      int i = this.spr_u201D_.length;
      this.spr_u2031__u222E_/* $VF was: spr‱∮ */(abyte);

      int j;
      for (int k = j = this.spr_u201D_[i - 1] = 0; k < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */(); k = j) {
         int l = i - 1;
         short short1 = (short)(this.spr_u201D_[i - 1] - this.spr_u201D_[j]);
         j++;
         this.spr_u201D_[l] = short1;
      }
   }

   public void spr_u257A__u222D_(com.spire.presentation.packages.sprxye arg0, com.spire.presentation.packages.sprxye arg1, com.spire.presentation.packages.sprxye arg2, com.spire.presentation.packages.sprxye arg3, com.spire.presentation.packages.sprxye arg4) {
      ((com.spire.presentation.packages.sprxye)(arg1)).spr_u2527__u222D_((com.spire.presentation.packages.sprxye)(arg0));
      this.spr_u233E__u222E_((com.spire.presentation.packages.sprxye)(arg1), (com.spire.presentation.packages.sprxye)(arg0), (com.spire.presentation.packages.sprxye)(arg2), (com.spire.presentation.packages.sprxye)(arg3), (com.spire.presentation.packages.sprxye)(arg4));
      return;
   }

   public static short spr_u25A0__u222E_/* $VF was: spr■∮ */(short i) {
      return (short)((i & 65535) % 3);
   }

   public void spr_u2536__u222D_/* $VF was: spr┶∭ */(sprxye sprxye, sprxye sprxye2, sprxye sprxye3, sprxye sprxye4, sprxye sprxye5) {
      int i = this.spr_u201D_.length;
      int i5 = 0;
      sprxye.spr_u201D_[0] = 1;

      for (int j = 0; i5 < i; i5 = j) {
         sprxye.spr_u201D_[j++] = 1;
      }

      int l;
      for (int i1 = l = 0; i1 < i - 1; i1 = l) {
         short[] ashort = sprxye.spr_u201D_;
         int i3 = i - 2 - l;
         short short13 = spr_u25A0__u222E_/* $VF was: spr■∮ */((short)((sprxye.spr_u201D_[l] & 3) + 2 * (sprxye.spr_u201D_[i - 1] & 3)));
         l++;
         ashort[i3] = short13;
      }

      sprxye.spr_u201D_[i - 1] = 0;
      short short1 = 1;

      int k;
      for (int j1 = k = 0; j1 < 2 * (i - 1) - 1; j1 = k) {
         for (int k1 = l = i - 1; k1 > 0; k1 = l) {
            int j3 = l;
            short short7 = sprxye.spr_u201D_[l - 1];
            l--;
            sprxye.spr_u201D_[j3] = short7;
         }

         sprxye.spr_u201D_[0] = 0;
         short short2 = spr_u253A__u222D_/* $VF was: spr┺∭ */((byte)(2 * sprxye.spr_u201D_[0] * sprxye.spr_u201D_[0]));
         short short3;
         short short5;
         short1 = (short)(
            (short5 = (short)(short1 ^ (short3 = spr_u2155__u222D_/* $VF was: spr⅕∭ */((short)(-short1), (short)(-sprxye.spr_u201D_[0]))) & (short1 ^ -short1))) + 1
         );

         for (int l1 = l = 0; l1 < i; l1 = l) {
            short short4 = (short)(short3 & (sprxye.spr_u201D_[l] ^ sprxye.spr_u201D_[l]));
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            short4 = (short)(short3 & (sprxye.spr_u201D_[l] ^ sprxye.spr_u201D_[l]));
            sprxye.spr_u201D_[l] = (short)(sprxye.spr_u201D_[l] ^ short4);
            int k3 = l;
            short short8 = (short)(sprxye.spr_u201D_[l] ^ short4);
            l++;
            sprxye.spr_u201D_[k3] = short8;
         }

         for (int i2 = l = 0; i2 < i; i2 = l) {
            short[] ashort1 = sprxye.spr_u201D_;
            int l3 = l;
            short short9 = spr_u253A__u222D_/* $VF was: spr┺∭ */((byte)(sprxye.spr_u201D_[l] + short2 * sprxye.spr_u201D_[l]));
            l++;
            ashort1[l3] = short9;
         }

         for (int j2 = l = 0; j2 < i; j2 = l) {
            short[] ashort2 = sprxye.spr_u201D_;
            int i4 = l;
            short short10 = spr_u253A__u222D_/* $VF was: spr┺∭ */((byte)(sprxye.spr_u201D_[l] + short2 * sprxye.spr_u201D_[l]));
            l++;
            ashort2[i4] = short10;
         }

         for (int k2 = l = 0; k2 < i - 1; k2 = l) {
            int j4 = l;
            short short11 = sprxye.spr_u201D_[l + 1];
            l++;
            sprxye.spr_u201D_[j4] = short11;
         }

         int k4 = i - 1;
         k++;
         sprxye.spr_u201D_[k4] = 0;
      }

      short short6 = sprxye.spr_u201D_[0];

      for (int l2 = l = 0; l2 < i - 1; l2 = l) {
         short[] ashort3 = this.spr_u201D_;
         int l4 = l;
         short short12 = spr_u253A__u222D_/* $VF was: spr┺∭ */((byte)(short6 * sprxye.spr_u201D_[i - 2 - l]));
         l++;
         ashort3[l4] = short12;
      }

      this.spr_u201D_[i - 1] = 0;
   }

   private void spr_u233E__u222E_(com.spire.presentation.packages.sprxye arg0, com.spire.presentation.packages.sprxye arg1, com.spire.presentation.packages.sprxye arg2, com.spire.presentation.packages.sprxye arg3, com.spire.presentation.packages.sprxye arg4) {
      short[] recoveredValue0 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= recoveredValue2) {
                  ((com.spire.presentation.packages.sprxye)(arg3)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(this), (com.spire.presentation.packages.sprxye)(arg2));
                  short[] recoveredValue11 = ((com.spire.presentation.packages.sprxye)(arg3)).spr_u201D_;
                  short recoveredValue12 = recoveredValue11[0];
                  int recoveredValue13 = (recoveredValue12 + 2);
                  short recoveredValue14 = (short)(recoveredValue13);
                  recoveredValue11[0] = recoveredValue14;
                  ((com.spire.presentation.packages.sprxye)(arg4)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg3), (com.spire.presentation.packages.sprxye)(this));
                  ((com.spire.presentation.packages.sprxye)(arg3)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg4), (com.spire.presentation.packages.sprxye)(arg2));
                  short[] recoveredValue15 = ((com.spire.presentation.packages.sprxye)(arg3)).spr_u201D_;
                  short recoveredValue16 = recoveredValue15[0];
                  int recoveredValue17 = (recoveredValue16 + 2);
                  short recoveredValue18 = (short)(recoveredValue17);
                  recoveredValue15[0] = recoveredValue18;
                  ((com.spire.presentation.packages.sprxye)(this)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg3), (com.spire.presentation.packages.sprxye)(arg4));
                  ((com.spire.presentation.packages.sprxye)(arg3)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(this), (com.spire.presentation.packages.sprxye)(arg2));
                  short[] recoveredValue19 = ((com.spire.presentation.packages.sprxye)(arg3)).spr_u201D_;
                  short recoveredValue20 = recoveredValue19[0];
                  int recoveredValue21 = (recoveredValue20 + 2);
                  short recoveredValue22 = (short)(recoveredValue21);
                  recoveredValue19[0] = recoveredValue22;
                  ((com.spire.presentation.packages.sprxye)(arg4)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg3), (com.spire.presentation.packages.sprxye)(this));
                  ((com.spire.presentation.packages.sprxye)(arg3)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg4), (com.spire.presentation.packages.sprxye)(arg2));
                  short[] recoveredValue23 = ((com.spire.presentation.packages.sprxye)(arg3)).spr_u201D_;
                  short recoveredValue24 = recoveredValue23[0];
                  int recoveredValue25 = (recoveredValue24 + 2);
                  short recoveredValue26 = (short)(recoveredValue25);
                  recoveredValue23[0] = recoveredValue26;
                  ((com.spire.presentation.packages.sprxye)(this)).spr_u252D__u222D_((com.spire.presentation.packages.sprxye)(arg3), (com.spire.presentation.packages.sprxye)(arg4));
                  return;
               } else {
                  short[] recoveredValue27 = ((com.spire.presentation.packages.sprxye)(this)).spr_u201D_;
                  short[] recoveredValue28 = ((com.spire.presentation.packages.sprxye)(arg0)).spr_u201D_;
                  short recoveredValue29 = recoveredValue28[recoveredValue8];
                  int recoveredValue30 = recoveredValue8 + (1);
                  recoveredValue27[recoveredValue8] = recoveredValue29;
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue30);
                  recoveredValue8 = recoveredValue31;
                  recoveredValue9 = recoveredValue32;
                  continue looprecoveredValue10;
               }
            }
         } else {
            short[] recoveredValue33 = ((com.spire.presentation.packages.sprxye)(arg2)).spr_u201D_;
            short[] recoveredValue34 = ((com.spire.presentation.packages.sprxye)(arg1)).spr_u201D_;
            short recoveredValue35 = recoveredValue34[recoveredValue4];
            int recoveredValue36 = -(recoveredValue35);
            short recoveredValue37 = (short)(recoveredValue36);
            int recoveredValue38 = recoveredValue4 + (1);
            recoveredValue33[recoveredValue4] = recoveredValue37;
            int recoveredValue39 = (int)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue38);
            recoveredValue4 = recoveredValue39;
            recoveredValue5 = recoveredValue40;
            continue looprecoveredValue6;
         }
      }
   }
}
