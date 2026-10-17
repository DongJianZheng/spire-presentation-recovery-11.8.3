package com.spire.presentation.packages;

public class sprhmq extends sprqpq {
   private int[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprhmq() {
      super(3, 1);
   }

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      return i >= (this.spr_u2031_ & 65535) && i < (this.spr_u2031_ & 65535) + (this.spr_u201D_ & 65535) ? this.spr_u203C_[i - (this.spr_u2031_ & 65535)] : 0;
   }

   public sprhmq(int i, int j) {
      super(i, j);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      sprhmq sprhmq;
      label60: {
         label56: {
            label55: {
               label54: {
                  label53: {
                     try {
                        sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                        sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                     } catch (Exception exception5) {
                        exception5.printStackTrace();

                        try {
                           sprhmq = this;
                           break label53;
                        } catch (Exception exception4) {
                           exception4.printStackTrace();
                           break label54;
                        }
                     }

                     sprhmq = this;
                  }

                  try {
                     sprhmq.spr_u2031_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
                     break label55;
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                  }
               }

               try {
                  sprhmq = this;
                  break label56;
               } catch (Exception exception2) {
                  sprhmq = this;
                  exception2.printStackTrace();
                  break label60;
               }
            }

            sprhmq = this;
         }

         try {
            sprhmq.spr_u201D_ = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
         } catch (Exception exception1) {
            sprhmq = this;
            exception1.printStackTrace();
            break label60;
         }

         sprhmq = this;
      }

      int[] aint = new int[this.spr_u201D_];
      boolean flag = true;
      sprhmq.spr_u203C_ = aint;

      int a;
      for (int j = a = 0; j < (this.spr_u201D_ & 65535); j = ++a) {
         try {
            this.spr_u203C_[a] = sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
