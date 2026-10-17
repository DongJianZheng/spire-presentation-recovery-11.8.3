package com.spire.presentation.packages;

public class sprznq extends sprqpq {
   private byte[] spr_u201D_;
   private sprsuq[] spr_u2031_;

   public sprznq(int i, int j) {
      super(i, j);
   }

   public sprznq() {
      super(3, 1);
   }

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.length; k = ++a) {
         if (i >= (this.spr_u2031_[a].spr_u2031_ & 4294967295L) && i <= (this.spr_u2031_[a].spr_u201D_ & 4294967295L)) {
            return (int)((this.spr_u2031_[a].spr_u203C_ & 4294967295L) + i - (this.spr_u2031_[a].spr_u2031_ & 4294967295L));
         }

         if (i < (this.spr_u2031_[a].spr_u201D_ & 4294967295L) && i < (this.spr_u2031_[a].spr_u2031_ & 4294967295L)) {
            break;
         }
      }

      return 0;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      sprznq sprznq;
      label84: {
         try {
            sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
            sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         } catch (Exception exception7) {
            sprznq = this;
            exception7.printStackTrace();
            break label84;
         }

         sprznq = this;
      }

      byte[] abyte = new byte[8192];
      boolean flag = true;
      sprznq.spr_u201D_ = abyte;

      int a;
      for (int l = a = 0; l < this.spr_u201D_.length; l = ++a) {
         try {
            this.spr_u201D_[a] = sprinq.spr_u232B__u252E_/* $VF was: spr⌫┮ */();
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }

      long k = 0L;

      label73: {
         try {
            k = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
         } catch (Exception exception6) {
            sprznq = this;
            exception6.printStackTrace();
            break label73;
         }

         sprznq = this;
      }

      sprsuq[] asprsuq = new sprsuq[(int)k];
      flag = true;
      sprznq.spr_u2031_ = asprsuq;

      int ax;
      for (int i1 = ax = 0; i1 < (k & 4294967295L); i1 = ++ax) {
         this.spr_u2031_[ax] = new sprsuq(null);

         label64: {
            label63: {
               label62: {
                  label61: {
                     try {
                        this.spr_u2031_[ax].spr_u2031_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     } catch (Exception exception5) {
                        exception5.printStackTrace();

                        try {
                           sprznq = this;
                           break label61;
                        } catch (Exception exception4) {
                           exception4.printStackTrace();
                           break label62;
                        }
                     }

                     sprznq = this;
                  }

                  try {
                     sprznq.spr_u2031_[ax].spr_u201D_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
                     break label63;
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                  }
               }

               try {
                  sprznq = this;
                  break label64;
               } catch (Exception exception2) {
                  exception2.printStackTrace();
                  continue;
               }
            }

            sprznq = this;
         }

         try {
            sprznq.spr_u2031_[ax].spr_u203C_ = sprinq.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
