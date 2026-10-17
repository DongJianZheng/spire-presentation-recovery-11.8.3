package com.spire.presentation.packages;

public class spryoq extends sprqpq {
   private sprsrq[] spr_u2031_;

   public spryoq(int i, int j) {
      super(i, j);
   }

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.length; k = ++a) {
         if (i >= (this.spr_u2031_[a].spr_u2031_ & 4294967295L) && i <= (this.spr_u2031_[a].spr_u203C_ & 4294967295L)) {
            return (int)((this.spr_u2031_[a].spr_u201D_ & 4294967295L) + i - (this.spr_u2031_[a].spr_u2031_ & 4294967295L));
         }

         if (i < (this.spr_u2031_[a].spr_u203C_ & 4294967295L) && i < (this.spr_u2031_[a].spr_u2031_ & 4294967295L)) {
            break;
         }
      }

      return 0;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      try {
         sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }

      long i = 0L;

      spryoq spryoq;
      label66: {
         try {
            i = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
         } catch (Exception exception6) {
            spryoq = this;
            exception6.printStackTrace();
            break label66;
         }

         spryoq = this;
      }

      sprsrq[] asprsrq = new sprsrq[(int)i];
      boolean flag = true;
      spryoq.spr_u2031_ = asprsrq;

      int a;
      for (int k = a = 0; k < (i & 4294967295L); k = ++a) {
         this.spr_u2031_[a] = new sprsrq(null);

         label57: {
            label56: {
               label55: {
                  label54: {
                     try {
                        this.spr_u2031_[a].spr_u2031_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     } catch (Exception exception5) {
                        exception5.printStackTrace();

                        try {
                           spryoq = this;
                           break label54;
                        } catch (Exception exception4) {
                           exception4.printStackTrace();
                           break label55;
                        }
                     }

                     spryoq = this;
                  }

                  try {
                     spryoq.spr_u2031_[a].spr_u203C_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     break label56;
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                  }
               }

               try {
                  spryoq = this;
                  break label57;
               } catch (Exception exception2) {
                  exception2.printStackTrace();
                  continue;
               }
            }

            spryoq = this;
         }

         try {
            spryoq.spr_u2031_[a].spr_u201D_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
