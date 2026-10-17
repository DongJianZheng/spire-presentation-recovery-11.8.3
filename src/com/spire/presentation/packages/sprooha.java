package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicInteger;

public final class sprooha implements sprqq<sprtnha>, sprmba<sprtnha> {
   public sprueka<String, sprtnha> spr_u2020_;
   public sprtnha spr_u2026_;
   public sprveha spr_u203C_;
   public sprfaka<sprueka<String, sprtnha>> spr_u201D_ ;
   public int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      throw new sprmmia();
   }

   @Override
   public void dispose() {
      long i = this.spr_u2031_;
      this.spr_u2031_ = -1;
      switch ((int)i) {
         case 1:

            this.spr_u201D_.dispose();
            return;
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public sprmba<sprtnha> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      AtomicInteger atomicinteger;
      if ((atomicinteger = new AtomicInteger(this.spr_u2031_)).compareAndSet(-2, 0)) {
         this.spr_u2031_ = atomicinteger.intValue();
         return this;
      } else {
         sprooha sprooha = new sprooha();
         sprooha.spr_u203C_ = this.spr_u203C_;
         return sprooha;
      }
   }

   public sprtnha spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean hasNext() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_;
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_ = -1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      switch ((int)(recoveredValue4)) {
         case 0: {
         com.spire.presentation.packages.sprooha recoveredValue5 = (com.spire.presentation.packages.sprooha)(this);
         looprecoveredValue6: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprooha recoveredValue7 = (com.spire.presentation.packages.sprooha)(recoveredValue5);
               recoveredValue5 = recoveredValue7;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprveha recoveredValue8 = ((com.spire.presentation.packages.sprooha)(this)).spr_u203C_;
               com.spire.presentation.packages.sprfaka recoveredValue9 = ((com.spire.presentation.packages.sprveha)(recoveredValue8)).spr_u222D__u00AC_();
               com.spire.presentation.packages.sprfaka recoveredValue10 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprfaka)(recoveredValue9)).spr_u25D0__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprfaka)(recoveredValue10));
               long recoveredValue11 = 4294967293L;
               int recoveredValue12 = (int)(recoveredValue3);
               int recoveredValue31;
               int recoveredValue32;
               tryExitrecoveredValue13: {
         tryExitrecoveredValue14: {
         try {
                  com.spire.presentation.packages.sprfaka recoveredValue15 = ((com.spire.presentation.packages.sprooha)(recoveredValue5)).spr_u201D_;
                  boolean recoveredValue16 = ((com.spire.presentation.packages.sprfaka)(recoveredValue15)).hasNext();
                  if (!((recoveredValue16 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprfaka recoveredValue17 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
                     java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprfaka)(recoveredValue17)).next();
                     com.spire.presentation.packages.sprueka recoveredValue19 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(recoveredValue18));
                     ((com.spire.presentation.packages.sprooha)(this)).spr_u2020_ = recoveredValue19;
                     com.spire.presentation.packages.sprueka recoveredValue20 = ((com.spire.presentation.packages.sprooha)(this)).spr_u2020_;
                     java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprueka)(recoveredValue20)).spr_u2540_();
                     com.spire.presentation.packages.sprtnha recoveredValue22 = (com.spire.presentation.packages.sprtnha)((java.lang.Object)(recoveredValue21));
                     ((com.spire.presentation.packages.sprooha)(this)).spr_u2026_ = recoveredValue22;
                     ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_ = 1;
                     int recoveredValue23 = 1;
                     recoveredValue12 = (int)(recoveredValue23);
                     int recoveredValue24 = 1;
                     recoveredValue31 = (int)(recoveredValue23);
         recoveredValue32 = (int)(recoveredValue24);
                     break tryExitrecoveredValue13;
                  }
                  
                  break tryExitrecoveredValue14;
               } catch (java.lang.Throwable recoveredValue27) {
                  int recoveredValue28 = recoveredValue12;
                  if (recoveredValue28 != 0) {
                     com.spire.presentation.packages.sprfaka recoveredValue29 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
                     ((com.spire.presentation.packages.sprfaka)(recoveredValue29)).dispose();
                     throw recoveredValue27;
                  } else {
                     com.spire.presentation.packages.sprfaka recoveredValue30 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
                     ((com.spire.presentation.packages.sprfaka)(recoveredValue30)).dispose();
                     throw recoveredValue27;
                  }
               }
               }
               joinrecoveredValue33: {
         if (recoveredValue3 != 0) {
                  
                  break joinrecoveredValue33;
               } else {
                  
                  break joinrecoveredValue33;
               }
               }
               com.spire.presentation.packages.sprfaka recoveredValue36 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprfaka)(recoveredValue36)).dispose();
               ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_ = -1;
               return ((0 & 1) != 0);
         
               }
               joinrecoveredValue37: {
         if (recoveredValue31 != 0) {
                  
                  break joinrecoveredValue37;
               } else {
                  
                  break joinrecoveredValue37;
               }
               }
               com.spire.presentation.packages.sprfaka recoveredValue40 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprfaka)(recoveredValue40)).dispose();
               return ((recoveredValue32 & 1) != 0);
            }
         }
         }
         case 1: {
         int recoveredValue41 = (int)(recoveredValue3);
         int recoveredValue60;
         int recoveredValue61;
         tryExitrecoveredValue42: {
   tryExitrecoveredValue43: {
   try {
            com.spire.presentation.packages.sprfaka recoveredValue44 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
            boolean recoveredValue45 = ((com.spire.presentation.packages.sprfaka)(recoveredValue44)).hasNext();
            if (!((recoveredValue45 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprfaka recoveredValue46 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               java.lang.Object recoveredValue47 = ((com.spire.presentation.packages.sprfaka)(recoveredValue46)).next();
               com.spire.presentation.packages.sprueka recoveredValue48 = (com.spire.presentation.packages.sprueka)((java.lang.Object)(recoveredValue47));
               ((com.spire.presentation.packages.sprooha)(this)).spr_u2020_ = recoveredValue48;
               com.spire.presentation.packages.sprueka recoveredValue49 = ((com.spire.presentation.packages.sprooha)(this)).spr_u2020_;
               java.lang.Object recoveredValue50 = ((com.spire.presentation.packages.sprueka)(recoveredValue49)).spr_u2540_();
               com.spire.presentation.packages.sprtnha recoveredValue51 = (com.spire.presentation.packages.sprtnha)((java.lang.Object)(recoveredValue50));
               ((com.spire.presentation.packages.sprooha)(this)).spr_u2026_ = recoveredValue51;
               ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_ = 1;
               int recoveredValue52 = 1;
               recoveredValue41 = (int)(recoveredValue52);
               int recoveredValue53 = 1;
               recoveredValue60 = (int)(recoveredValue52);
   recoveredValue61 = (int)(recoveredValue53);
               break tryExitrecoveredValue42;
            }
            
            break tryExitrecoveredValue43;
         } catch (java.lang.Throwable recoveredValue56) {
            int recoveredValue57 = recoveredValue41;
            if (recoveredValue57 != 0) {
               com.spire.presentation.packages.sprfaka recoveredValue58 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprfaka)(recoveredValue58)).dispose();
               throw recoveredValue56;
            } else {
               com.spire.presentation.packages.sprfaka recoveredValue59 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprfaka)(recoveredValue59)).dispose();
               throw recoveredValue56;
            }
         }
         }
         joinrecoveredValue62: {
   if (recoveredValue3 != 0) {
            
            break joinrecoveredValue62;
         } else {
            
            break joinrecoveredValue62;
         }
         }
         com.spire.presentation.packages.sprfaka recoveredValue65 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprfaka)(recoveredValue65)).dispose();
         ((com.spire.presentation.packages.sprooha)(this)).spr_u2031_ = -1;
         return ((0 & 1) != 0);
   
         }
         joinrecoveredValue66: {
   if (recoveredValue60 != 0) {
            
            break joinrecoveredValue66;
         } else {
            
            break joinrecoveredValue66;
         }
         }
         com.spire.presentation.packages.sprfaka recoveredValue69 = ((com.spire.presentation.packages.sprooha)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprfaka)(recoveredValue69)).dispose();
         return ((recoveredValue61 & 1) != 0);
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }
   @Override
   public sprtca<sprtnha> iterator() {
      return this.spr_u222D__u00AC_();
   }

   @Override
   public sprtnha next() {
      return this.spr_u253A__u2536_();
   }


   public sprooha(com.spire.presentation.packages.sprtfha arg0) {
      this();
      return;
   }

   private sprooha() {
      super();
      com.spire.presentation.packages.sprfaka recoveredValue1 = new com.spire.presentation.packages.sprfaka();
      this.spr_u201D_ = (com.spire.presentation.packages.sprfaka<com.spire.presentation.packages.sprueka<java.lang.String, com.spire.presentation.packages.sprtnha>>)(recoveredValue1);
      com.spire.presentation.packages.sprueka recoveredValue3 = new com.spire.presentation.packages.sprueka();
      this.spr_u2020_ = (com.spire.presentation.packages.sprueka<java.lang.String, com.spire.presentation.packages.sprtnha>)(recoveredValue3);
      return;
   }
}
