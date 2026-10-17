package com.spire.presentation.packages;

public class sprytq extends sprqpq {
   private int[] spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public sprytq(int i, int j) {
      super(i, j);
   }

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      return i >= (this.spr_u201D_ & 4294967295L) && i < (this.spr_u201D_ & 4294967295L) + (this.spr_u2031_ & 4294967295L) ? this.spr_u203C_[(int)(i - (this.spr_u201D_ & 4294967295L))] : 0;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      sprytq sprytq;
      label60: {
         label56: {
            label55: {
               label54: {
                  label53: {
                     try {
                        sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                        sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     } catch (Exception exception5) {
                        exception5.printStackTrace();

                        try {
                           sprytq = this;
                           break label53;
                        } catch (Exception exception4) {
                           exception4.printStackTrace();
                           break label54;
                        }
                     }

                     sprytq = this;
                  }

                  try {
                     sprytq.spr_u201D_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     break label55;
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                  }
               }

               try {
                  sprytq = this;
                  break label56;
               } catch (Exception exception2) {
                  sprytq = this;
                  exception2.printStackTrace();
                  break label60;
               }
            }

            sprytq = this;
         }

         try {
            sprytq.spr_u2031_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         } catch (Exception exception1) {
            sprytq = this;
            exception1.printStackTrace();
            break label60;
         }

         sprytq = this;
      }

      int[] aint = new int[(int)this.spr_u2031_];
      boolean flag = true;
      sprytq.spr_u203C_ = aint;

      int a;
      for (int j = a = 0; j < (this.spr_u2031_ & 4294967295L); j = ++a) {
         try {
            this.spr_u203C_[a] = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
