package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbcja;
import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfcda;
import com.spire.presentation.packages.sprfsz;
import com.spire.presentation.packages.sprjiha;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprmeda;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsoha;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwyca;
import com.spire.presentation.packages.sprzqca;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class sprgvca extends spreen {
   private int spr_u232D_;
   private static int spr_u222E_ = 65536;
   private int spr_u232C_ = spr_u222E_;
   private int spr_u224B_;
   private Object spr_uFE34_;
   private int spr_u2042_;
   private boolean spr_u2030_;
   private Queue<Integer> spr_uFE3C_;
   private long spr_u2023_;
   private int spr_u2013_;
   private boolean spr_uFEFF__u2014_;
   private boolean spr_u00AC_;
   private static int spr_uFE3B_ = 4;
   private spreen spr_u203B_;
   private Object spr_u00A7_;
   private volatile RuntimeException spr_u2046_;
   private sprmeda spr_u2122_;
   private ArrayList<sprwyca> spr_u2021_;
   private int spr_u2022_;
   private int spr_u00AE_;
   private sprjiha spr_u00A9_;
   private int spr_u2019_;
   private long spr_u00B6_;
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private Object spr_u2020_ = new Object();
   private int spr_u2026_;
   private Queue<Integer> spr_u203C_;
   public ThreadPoolExecutor spr_u201D_;
   public final ArrayBlockingQueue<Runnable> spr_u2031_;

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   public sprgvca(spreen spreen, int i) {
      this(spreen, i, 0, false);
   }

   public sprgvca(spreen spreen, boolean i) {
      this(spreen, 6, 0, (boolean)i);
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u2046_ != null) {
         this.spr_u2018_ = true;
         RuntimeException runtimeexception = this.spr_u2046_;
         this.spr_u2046_ = null;
         throw runtimeexception;
      }

      if (!this.spr_u2018_) {
         if (!this.spr_u201C_) {
            this.spr_u2153__u2158_/* $VF was: spr⅓⅘ */(true);
            if (!this.spr_uFEFF__u2014_) {
               this.spr_u203B_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }

            this.spr_u201C_ = true;
         }
      }
   }

   public int spr_u3181__u2503_/* $VF was: sprㆁ┃ */() {
      return this.spr_u232C_;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   public void spr_u254B__u2158_/* $VF was: spr╋⅘ */() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2021_ = null;
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      if (i < 1024) {
         throw new IllegalArgumentException(
            sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0006\u0011\"\u0002!\u0016\u0017\r>\u0001d\t1\u00170D&\u0001d\u00036\u0001%\u0010!\u0016d\u0010,\u0005*DuTvPd\u0006=\u0010!\u0017In\u0014\u00056\u0005)\u00010\u00016D*\u0005)\u0001~D\u0006\u0011\"\u0002!\u0016\u0017\r>\u0001"
            )
         );
      }

      this.spr_u232C_ = i;
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u203B_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   public sprgvca(spreen spreen, int i, int j, boolean k) {
      this.spr_uFE34_ = new Object();
      this.spr_u00A7_ = new Object();
      this.spr_u2031_ = new ArrayBlockingQueue<>(5);
      this.spr_u201D_ = new ThreadPoolExecutor(2, 2, 10L, TimeUnit.SECONDS, this.spr_u2031_);
      this.spr_u2023_ = 26942L;
      this.spr_u203B_ = spreen;
      this.spr_u2022_ = i;
      this.spr_u2530__u2504_/* $VF was: spr┰┄ */(j);
      this.spr_uFEFF__u2014_ = (boolean)k;
      this.spr_u2541__u2158_/* $VF was: spr╁⅘ */(16);
   }

   public int spr_u25CD__u2501_/* $VF was: spr◍━ */() {
      return this.spr_u224B_;
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      boolean flag = false;
      if (this.spr_u201C_) {
         throw new IllegalStateException();
      }

      if (this.spr_u2046_ != null) {
         this.spr_u2018_ = true;
         RuntimeException runtimeexception = this.spr_u2046_;
         this.spr_u2046_ = null;
         throw runtimeexception;
      }

      if (j != 0) {
         if (!this.spr_u00AC_) {
            this.spr_u257B__u2159_/* $VF was: spr╻⅙ */();
            this.spr_u00AC_ = true;
         }

         int i1;
         do {
            this.spr_u254B__u2159_/* $VF was: spr╋⅙ */(false, flag);
            flag = false;
            int k = -1;
            sprgvca sprgvca;
            if (this.spr_u2013_ >= 0) {
               sprgvca = this;
               k = this.spr_u2013_;
            } else {
               if (this.spr_uFE3C_.size() == 0) {
                  flag = true;
                  i1 = j;
                  continue;
               }

               k = this.spr_uFE3C_.poll();
               sprgvca = this;
               this.spr_u2042_++;
            }

            sprwyca sprwyca;
            int l = (sprwyca = sprgvca.spr_u2021_.get(k)).spr_u203C_.length - sprwyca.spr_u2020_ > j ? j : sprwyca.spr_u203C_.length - sprwyca.spr_u2020_;
            sprwyca.spr_u00B6_ = this.spr_u2042_;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprwyca.spr_u203C_), sprwyca.spr_u2020_, l);
            j -= l;
            i += l;
            sprwyca.spr_u2020_ += l;
            if (sprwyca.spr_u2020_ == sprwyca.spr_u203C_.length) {
               i1 = j;
               this.spr_u201D_.execute(new sprfcda(this, sprwyca));
               this.spr_u2013_ = -1;
            } else {
               this.spr_u2013_ = k;
               i1 = j;
            }
         } while (i1 > 0);
      }
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   public sprgvca(spreen spreen) {
      this(spreen, 6, 0, false);
   }

   public void spr_u2157__u2158_/* $VF was: spr⅗⅘ */(spreen spreen) {
      if (this.spr_u00AC_) {
         this.spr_u203C_.clear();
         this.spr_uFE3C_.clear();
         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2021_.iterator();

         while (iterator1.hasNext()) {
            sprwyca sprwyca = (sprwyca)iterator.next();
            iterator1 = iterator;
            this.spr_uFE3C_.add(sprwyca.spr_u201D_);
            sprwyca.spr_u00B6_ = -1;
         }

         this.spr_u00AC_ = false;
         this.spr_u00B6_ = 0L;
         this.spr_u2122_ = new sprmeda();
         this.spr_u201C_ = false;
         this.spr_u2013_ = -1;
         this.spr_u2042_ = -1;
         this.spr_u232D_ = -1;
         this.spr_u2026_ = -1;
         this.spr_u203B_ = spreen;
      }
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return false;
   }

   public void spr_u2541__u2158_/* $VF was: spr╁⅘ */(int i) {
      if (i < 4) {
         throw new IllegalArgumentException(
            sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("tOAlLH_KK~XGK]4$iOKOTKMKK\u000eWOTK\u0003\u000eoOU[\\\u000eT[JZ\u0019L\\\u000e\r\u000eV\\\u0019IKKXZ\\\\\u0017")
         );
      }

      this.spr_u2019_ = i;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      if (this.spr_u2046_ != null) {
         this.spr_u2018_ = true;
         RuntimeException runtimeexception = this.spr_u2046_;
         this.spr_u2046_ = null;
         throw runtimeexception;
      }

      if (!this.spr_u2018_) {
         this.spr_u2153__u2158_/* $VF was: spr⅓⅘ */(false);
      }
   }

   public sprgvca(spreen spreen, int i, boolean j) {
      this(spreen, 6, 0, (boolean)j);
   }

   public int spr_u258C__u2503_/* $VF was: spr▌┃ */() {
      return this.spr_u00AE_;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u203B_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public long spr_u2587__u2447_/* $VF was: spr▇⑇ */() {
      return this.spr_u00B6_;
   }

   public int spr_u222E__u2159_/* $VF was: spr∮⅙ */() {
      return this.spr_u2019_;
   }

   private void spr_u2153__u2158_(boolean arg0) {
      boolean recoveredValue0 = this.spr_u201C_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = this.spr_u2030_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            int recoveredValue2 = this.spr_u2013_;
            if (recoveredValue2 < 0) {
               if ((arg0 ? 1 : 0) == 0) {
                  this.spr_u254B__u2159_((boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  return;
               } else {
                  this.spr_u254B__u2159_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  this.spr_u2026__u2159_();
                  return;
               }
            } else {
               java.util.ArrayList recoveredValue3 = this.spr_u2021_;
               int recoveredValue4 = this.spr_u2013_;
               java.lang.Object recoveredValue5 = ((java.util.ArrayList)(recoveredValue3)).get((int)(recoveredValue4));
               com.spire.presentation.packages.sprwyca recoveredValue6 = (com.spire.presentation.packages.sprwyca)(recoveredValue5);
               com.spire.presentation.packages.sprwyca recoveredValue7 = recoveredValue6;
               this.spr_u2247__u2159_((java.lang.Object)(recoveredValue7));
               this.spr_u2013_ = -1;
               if ((arg0 ? 1 : 0) == 0) {
                  this.spr_u254B__u2159_((boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  return;
               } else {
                  this.spr_u254B__u2159_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  this.spr_u2026__u2159_();
                  return;
               }
            }
         } else {
            return;
         }
      } else {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException();
         throw recoveredValue9;
      }
   }

   private void spr_u254B__u2159_(boolean arg0, boolean arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2030_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      ((com.spire.presentation.packages.sprgvca)(this)).spr_u2030_ = ((1 & 1) != 0);
      joinrecoveredValue1: {
if ((arg0 ? 1 : 0) != 0) {
         tryExitrecoveredValue2: {
   try {
            com.spire.presentation.packages.sprjiha recoveredValue3 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A9_;
            boolean recoveredValue4 = ((com.spire.presentation.packages.sprjiha)(recoveredValue3)).spr_u2446__u21C7__uFEFF__u2014_();
            
            break tryExitrecoveredValue2;
         } catch (com.spire.presentation.packages.sprsoha recoveredValue6) {
            
            break tryExitrecoveredValue2;
         }
         }
         
         break joinrecoveredValue1;
      } else {
         if ((arg1 ? 1 : 0) == 0) {
            
            break joinrecoveredValue1;
         } else {
            tryExitrecoveredValue10: {
      try {
               com.spire.presentation.packages.sprjiha recoveredValue11 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A9_;
               boolean recoveredValue12 = ((com.spire.presentation.packages.sprjiha)(recoveredValue11)).spr_u2446__u21C7__uFEFF__u2014_();
               
               break tryExitrecoveredValue10;
            } catch (com.spire.presentation.packages.sprsoha recoveredValue14) {
               
               break tryExitrecoveredValue10;
            }
            }
            
            break joinrecoveredValue1;
         }
      }
      }
      looprecoveredValue17: while (true) {
         int recoveredValue18 = -1;
         int recoveredValue23;
         joinrecoveredValue19: {
   if ((arg0 ? 1 : 0) == 0) {
            if ((arg1 ? 1 : 0) == 0) {
               recoveredValue23 = (int)(0);
               break joinrecoveredValue19;
            } else {
               recoveredValue23 = (int)(-1);
               break joinrecoveredValue19;
            }
         } else {
            recoveredValue23 = (int)(200);
            break joinrecoveredValue19;
         }
         }
         int recoveredValue24 = recoveredValue23;
         int recoveredValue25 = -1;
         int recoveredValue26 = (int)(recoveredValue18);
         int recoveredValue27 = (int)(recoveredValue24);
         int recoveredValue28 = (int)(recoveredValue25);
         looprecoveredValue29: while (true) {
            int recoveredValue30 = -1;
            java.util.Queue recoveredValue31 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
            java.util.Queue recoveredValue32 = recoveredValue31;
            int recoveredValue46;
            monitorExitrecoveredValue33: {
      synchronized ((java.lang.Object)(recoveredValue31)) {
            java.util.Queue recoveredValue34 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
            int recoveredValue35 = ((java.util.Queue)(recoveredValue34)).size();
            int recoveredValue44;
            joinrecoveredValue36: {
      if (recoveredValue35 <= 0) {
               recoveredValue44 = (int)(recoveredValue30);
               break joinrecoveredValue36;
            } else {
               java.util.Queue recoveredValue38 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
               java.lang.Object recoveredValue39 = ((java.util.Queue)(recoveredValue38)).poll();
               java.lang.Integer recoveredValue40 = (java.lang.Integer)((java.lang.Object)(recoveredValue39));
               int recoveredValue41 = ((java.lang.Integer)(recoveredValue40)).intValue();
               int recoveredValue42 = recoveredValue41;
               recoveredValue44 = (int)(recoveredValue42);
               break joinrecoveredValue36;
            }
            }
            recoveredValue46 = (int)(recoveredValue44);
            break monitorExitrecoveredValue33;
      
            }
            }
            int recoveredValue97;
            int recoveredValue98;
            java.lang.Object recoveredValue99;
            joinrecoveredValue47: {
      if (recoveredValue46 < 0) {
               recoveredValue97 = (int)(recoveredValue26);
      recoveredValue98 = (int)(recoveredValue27);
      recoveredValue99 = (java.lang.Object)(recoveredValue32);
               break joinrecoveredValue47;
            } else {
               java.util.ArrayList recoveredValue49 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2021_;
               java.lang.Object recoveredValue50 = ((java.util.ArrayList)(recoveredValue49)).get((int)(recoveredValue46));
               com.spire.presentation.packages.sprwyca recoveredValue51 = (com.spire.presentation.packages.sprwyca)((java.lang.Object)(recoveredValue50));
               com.spire.presentation.packages.sprwyca recoveredValue52 = recoveredValue51;
               int recoveredValue53 = ((com.spire.presentation.packages.sprwyca)(recoveredValue51)).spr_u00B6_;
               int recoveredValue54 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u232D_;
               int recoveredValue55 = (recoveredValue54 + 1);
               if (recoveredValue53 == recoveredValue55) {
                  int recoveredValue56 = -1;
                  com.spire.presentation.packages.spreen recoveredValue57 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203B_;
                  byte[] recoveredValue58 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u201C_;
                  int recoveredValue59 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u2018_;
                  ((com.spire.presentation.packages.spreen)(recoveredValue57)).spr_u215F__u00A9_((byte[])(recoveredValue58), (int)(0), (int)(recoveredValue59));
                  com.spire.presentation.packages.sprmeda recoveredValue60 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_;
                  int recoveredValue61 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u2026_;
                  int recoveredValue62 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u2020_;
                  ((com.spire.presentation.packages.sprmeda)(recoveredValue60)).spr_u253C__u2158_((int)(recoveredValue61), (int)(recoveredValue62));
                  long recoveredValue63 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00B6_;
                  int recoveredValue64 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u2020_;
                  long recoveredValue65 = (long)(recoveredValue64);
                  long recoveredValue66 = (recoveredValue63 + recoveredValue65);
                  ((com.spire.presentation.packages.sprgvca)(this)).spr_u00B6_ = recoveredValue66;
                  ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u2020_ = 0;
                  int recoveredValue67 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprgvca)(this)).spr_u232D_ = recoveredValue67;
                  java.util.Queue recoveredValue68 = ((com.spire.presentation.packages.sprgvca)(this)).spr_uFE3C_;
                  int recoveredValue69 = ((com.spire.presentation.packages.sprwyca)(recoveredValue52)).spr_u201D_;
                  java.lang.Integer recoveredValue70 = java.lang.Integer.valueOf((int)(recoveredValue69));
                  boolean recoveredValue71 = ((java.util.Queue)(recoveredValue68)).add((java.lang.Object)(recoveredValue70));
                  int recoveredValue76;
                  joinrecoveredValue72: {
            if (recoveredValue27 != -1) {
                     recoveredValue76 = (int)(recoveredValue27);
                     break joinrecoveredValue72;
                  } else {
                     int recoveredValue74 = 0;
                     recoveredValue76 = (int)(recoveredValue74);
                     break joinrecoveredValue72;
                  }
                  }
                  recoveredValue97 = (int)(recoveredValue56);
      recoveredValue98 = (int)(recoveredValue76);
      recoveredValue99 = (java.lang.Object)(recoveredValue52);
                  break joinrecoveredValue47;
               } else {
                  java.util.Queue recoveredValue78 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
                  java.util.Queue recoveredValue79 = recoveredValue78;
                  monitorExitrecoveredValue80: {
            synchronized ((java.lang.Object)(recoveredValue78)) {
                  java.util.Queue recoveredValue81 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
                  java.lang.Integer recoveredValue82 = java.lang.Integer.valueOf((int)(recoveredValue46));
                  boolean recoveredValue83 = ((java.util.Queue)(recoveredValue81)).add((java.lang.Object)(recoveredValue82));
                  
                  break monitorExitrecoveredValue80;
            
                  }
                  }
                  if (recoveredValue26 != recoveredValue46) {
                     if (recoveredValue26 != -1) {
                        recoveredValue97 = (int)(recoveredValue26);
      recoveredValue98 = (int)(recoveredValue27);
      recoveredValue99 = (java.lang.Object)(recoveredValue52);
                        break joinrecoveredValue47;
                     } else {
                        int recoveredValue86 = recoveredValue46;
                        recoveredValue97 = (int)(recoveredValue86);
      recoveredValue98 = (int)(recoveredValue27);
      recoveredValue99 = (java.lang.Object)(recoveredValue52);
                        break joinrecoveredValue47;
                     }
                  } else {
                     java.lang.Object recoveredValue94;
                     tryExitrecoveredValue88: {
               try {
                        com.spire.presentation.packages.sprjiha recoveredValue89 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A9_;
                        boolean recoveredValue90 = ((com.spire.presentation.packages.sprjiha)(recoveredValue89)).spr_u2446__u21C7__uFEFF__u2014_();
                        recoveredValue94 = (java.lang.Object)(recoveredValue79);
                        break tryExitrecoveredValue88;
                     } catch (com.spire.presentation.packages.sprsoha recoveredValue92) {
                        recoveredValue94 = (java.lang.Object)(recoveredValue92);
                        break tryExitrecoveredValue88;
                     }
                     }
                     int recoveredValue95 = -1;
                     recoveredValue97 = (int)(recoveredValue95);
      recoveredValue98 = (int)(recoveredValue27);
      recoveredValue99 = (java.lang.Object)(recoveredValue52);
                     break joinrecoveredValue47;
                  }
               }
            }
            }
            if (recoveredValue46 >= 0) {
               int recoveredValue100 = (int)(recoveredValue97);
               int recoveredValue101 = (int)(recoveredValue98);
               int recoveredValue102 = (int)(recoveredValue46);
               recoveredValue26 = recoveredValue100;
               recoveredValue27 = recoveredValue101;
               recoveredValue28 = recoveredValue102;
               continue looprecoveredValue29;
            } else {
               if ((arg0 ? 1 : 0) == 0) {
                  ((com.spire.presentation.packages.sprgvca)(this)).spr_u2030_ = ((0 & 1) != 0);
                  return;
               } else {
                  int recoveredValue103 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u232D_;
                  int recoveredValue104 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2026_;
                  if (recoveredValue103 != recoveredValue104) {
                     continue looprecoveredValue17;
                  } else {
                     ((com.spire.presentation.packages.sprgvca)(this)).spr_u2030_ = ((0 & 1) != 0);
                     return;
                  }
               }
            }
         }
      }
   }

   private void spr_u2530__u2504_(int value) {
      this.spr_u00AE_ = value;
   }

   public static void spr_u257A__u2159_(com.spire.presentation.packages.sprgvca arg0, java.lang.Object arg1) {
      arg0.spr_u2247__u2159_((java.lang.Object)(arg1));
      return;
   }

   private void spr_u257B__u2159_() {
      java.util.LinkedList recoveredValue1 = new java.util.LinkedList();
      ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_ = recoveredValue1;
      java.util.LinkedList recoveredValue3 = new java.util.LinkedList();
      ((com.spire.presentation.packages.sprgvca)(this)).spr_uFE3C_ = recoveredValue3;
      java.util.ArrayList recoveredValue5 = new java.util.ArrayList();
      ((com.spire.presentation.packages.sprgvca)(this)).spr_u2021_ = recoveredValue5;
      int recoveredValue6 = com.spire.presentation.packages.sprgvca.spr_uFE3B_;
      int recoveredValue7 = com.spire.presentation.packages.sprbcja.spr_u00AE__u232C__uFEFF__u2014_();
      int recoveredValue8 = (recoveredValue6 * recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2019_;
      int recoveredValue11 = java.lang.Math.min((int)(recoveredValue8), (int)(recoveredValue10));
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue12) {
            com.spire.presentation.packages.sprjiha recoveredValue18 = new com.spire.presentation.packages.sprjiha((boolean)(((0 & 1) != 0)));
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A9_ = recoveredValue18;
            com.spire.presentation.packages.sprmeda recoveredValue20 = new com.spire.presentation.packages.sprmeda();
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_ = recoveredValue20;
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2013_ = -1;
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2042_ = -1;
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u232D_ = -1;
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2026_ = -1;
            return;
         } else {
            java.util.ArrayList recoveredValue21 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2021_;
            com.spire.presentation.packages.sprwyca recoveredValue26 = new com.spire.presentation.packages.sprwyca((int)((((com.spire.presentation.packages.sprgvca)(this)).spr_u232C_)), (int)((((com.spire.presentation.packages.sprgvca)(this)).spr_u2022_)), (int)((((com.spire.presentation.packages.sprgvca)(this)).spr_u258C__u2503_())), (int)(recoveredValue14));
            boolean recoveredValue27 = ((java.util.ArrayList)(recoveredValue21)).add((java.lang.Object)(recoveredValue26));
            java.util.Queue recoveredValue28 = ((com.spire.presentation.packages.sprgvca)(this)).spr_uFE3C_;
            int recoveredValue29 = recoveredValue14 + (1);
            java.lang.Integer recoveredValue30 = java.lang.Integer.valueOf((int)(recoveredValue14));
            boolean recoveredValue31 = ((java.util.Queue)(recoveredValue28)).add((java.lang.Object)(recoveredValue30));
            int recoveredValue32 = (int)(recoveredValue29);
            int recoveredValue33 = (int)(recoveredValue29);
            recoveredValue14 = recoveredValue32;
            recoveredValue15 = recoveredValue33;
            continue looprecoveredValue16;
         }
      }
   }

   private void spr_u2026__u2159_() {
      byte[] recoveredValue0 = new byte[128];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzqca recoveredValue3 = new com.spire.presentation.packages.sprzqca();
      com.spire.presentation.packages.sprzqca recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2022_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u251A__u2503_((int)(recoveredValue5), (boolean)(((0 & 1) != 0)));
      int recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u203C_ = null;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2122_ = 0;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2020_ = 0;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2046_ = recoveredValue1;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2026_ = 0;
      int recoveredValue8 = recoveredValue1.length;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u00B6_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2588__u2503_((int)(4));
      int recoveredValue10 = recoveredValue9;
      if (recoveredValue9 == 1) {
         int recoveredValue11 = recoveredValue1.length;
         int recoveredValue12 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u00B6_;
         int recoveredValue13 = (recoveredValue11 - recoveredValue12);
         if (recoveredValue13 <= 0) {
            int recoveredValue14 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u222B__u2504_();
            com.spire.presentation.packages.sprmeda recoveredValue15 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprmeda)(recoveredValue15)).spr_u2531__u2505_();
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u224B_ = recoveredValue16;
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue17 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203B_;
            int recoveredValue18 = recoveredValue1.length;
            int recoveredValue19 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u00B6_;
            int recoveredValue20 = (recoveredValue18 - recoveredValue19);
            ((com.spire.presentation.packages.spreen)(recoveredValue17)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue20));
            int recoveredValue21 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u222B__u2504_();
            com.spire.presentation.packages.sprmeda recoveredValue22 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_;
            int recoveredValue23 = ((com.spire.presentation.packages.sprmeda)(recoveredValue22)).spr_u2531__u2505_();
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u224B_ = recoveredValue23;
            return;
         }
      } else {
         if (!(recoveredValue10 == 0)) {
            java.lang.String[] recoveredValue25;
            java.lang.String recoveredValue26;
            java.lang.String recoveredValue27;
            java.lang.String recoveredValue28;
            java.lang.String recoveredValue29;
            java.lang.RuntimeException recoveredValue30 = new java.lang.RuntimeException((switch (0) { default -> {
               recoveredValue25 = new java.lang.String[2];
               recoveredValue26 = "\u0000!\u0002(\u00050\r*\u0003~D";
               recoveredValue27 = com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
               ((java.lang.Object[])(recoveredValue25))[0] = recoveredValue27;
               recoveredValue28 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u2019_;
               ((java.lang.Object[])(recoveredValue25))[1] = recoveredValue28;
               recoveredValue29 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue25));
               yield (java.lang.String)(recoveredValue29);
            } }));
            throw recoveredValue30;
         }
         int recoveredValue31 = recoveredValue1.length;
         int recoveredValue32 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u00B6_;
         int recoveredValue33 = (recoveredValue31 - recoveredValue32);
         if (recoveredValue33 <= 0) {
            int recoveredValue34 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u222B__u2504_();
            com.spire.presentation.packages.sprmeda recoveredValue35 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_;
            int recoveredValue36 = ((com.spire.presentation.packages.sprmeda)(recoveredValue35)).spr_u2531__u2505_();
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u224B_ = recoveredValue36;
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue37 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203B_;
            int recoveredValue38 = recoveredValue1.length;
            int recoveredValue39 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u00B6_;
            int recoveredValue40 = (recoveredValue38 - recoveredValue39);
            ((com.spire.presentation.packages.spreen)(recoveredValue37)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue40));
            int recoveredValue41 = ((com.spire.presentation.packages.sprzqca)(recoveredValue4)).spr_u222B__u2504_();
            com.spire.presentation.packages.sprmeda recoveredValue42 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2122_;
            int recoveredValue43 = ((com.spire.presentation.packages.sprmeda)(recoveredValue42)).spr_u2531__u2505_();
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u224B_ = recoveredValue43;
            return;
         }
      }
   }

   private void spr_u2247__u2159_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprwyca recoveredValue0 = (com.spire.presentation.packages.sprwyca)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprwyca recoveredValue1 = recoveredValue0;
      try {
         int recoveredValue2 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u201D_;
         int recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprmeda recoveredValue5 = new com.spire.presentation.packages.sprmeda();
         com.spire.presentation.packages.sprmeda recoveredValue6 = recoveredValue5;
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u203C_;
         int recoveredValue8 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u2020_;
         ((com.spire.presentation.packages.sprmeda)(recoveredValue6)).spr_u2242__u2505_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue8));
         boolean recoveredValue9 = this.spr_u25A5__u2158_((com.spire.presentation.packages.sprwyca)(recoveredValue1));
         int recoveredValue10 = ((com.spire.presentation.packages.sprmeda)(recoveredValue6)).spr_u2531__u2505_();
         ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u2026_ = recoveredValue10;
         java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprgvca)(this)).spr_uFE34_;
         java.lang.Object recoveredValue12 = recoveredValue11;
         monitorExitrecoveredValue13: {
   synchronized ((java.lang.Object)(recoveredValue11)) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u00B6_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2026_;
         joinrecoveredValue16: {
   if (recoveredValue14 <= recoveredValue15) {
            
            break joinrecoveredValue16;
         } else {
            int recoveredValue18 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u00B6_;
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2026_ = recoveredValue18;
            
            break joinrecoveredValue16;
         }
         }
         
         break monitorExitrecoveredValue13;
   
         }
         }
         java.util.Queue recoveredValue21 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
         java.util.Queue recoveredValue22 = recoveredValue21;
         monitorExitrecoveredValue23: {
   synchronized ((java.lang.Object)(recoveredValue21)) {
         java.util.Queue recoveredValue24 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u203C_;
         int recoveredValue25 = ((com.spire.presentation.packages.sprwyca)(recoveredValue1)).spr_u201D_;
         java.lang.Integer recoveredValue26 = java.lang.Integer.valueOf((int)(recoveredValue25));
         boolean recoveredValue27 = ((java.util.Queue)(recoveredValue24)).add((java.lang.Object)(recoveredValue26));
         
         break monitorExitrecoveredValue23;
   
         }
         }
         com.spire.presentation.packages.sprjiha recoveredValue29 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A9_;
         boolean recoveredValue30 = ((com.spire.presentation.packages.sprjiha)(recoveredValue29)).spr_u2247__u21C7__uFEFF__u2014_();
         return;
      } catch (java.lang.RuntimeException recoveredValue31) {
         java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u00A7_;
         java.lang.Object recoveredValue33 = recoveredValue32;
         monitorExitrecoveredValue34: {
   synchronized ((java.lang.Object)(recoveredValue32)) {
         java.lang.RuntimeException recoveredValue35 = ((com.spire.presentation.packages.sprgvca)(this)).spr_u2046_;
         joinrecoveredValue36: {
   if (recoveredValue35 == null) {
            
            break joinrecoveredValue36;
         } else {
            ((com.spire.presentation.packages.sprgvca)(this)).spr_u2046_ = recoveredValue31;
            
            break joinrecoveredValue36;
         }
         }
         
         break monitorExitrecoveredValue34;
   
         }
         }
         return;
      }
   }

   private boolean spr_u25A5__u2158_(com.spire.presentation.packages.sprwyca arg0) {
      com.spire.presentation.packages.sprzqca recoveredValue0 = ((com.spire.presentation.packages.sprwyca)(arg0)).spr_u2031_;
      com.spire.presentation.packages.sprzqca recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2516__u2503_();
      ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2122_ = 0;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwyca)(arg0)).spr_u2020_;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2020_ = recoveredValue3;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2026_ = 0;
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sprwyca)(arg0)).spr_u201C_;
      int recoveredValue5 = recoveredValue4.length;
      ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u00B6_ = recoveredValue5;
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2588__u2503_((int)(0));
         int recoveredValue8 = ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2020_;
         if (recoveredValue8 > 0) {
            continue looprecoveredValue6;
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u00B6_;
            if (recoveredValue9 == 0) {
               continue looprecoveredValue6;
            } else {
               int recoveredValue10 = ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u2588__u2503_((int)(2));
               int recoveredValue11 = recoveredValue10;
               long recoveredValue12 = ((com.spire.presentation.packages.sprzqca)(recoveredValue1)).spr_u00AE_;
               int recoveredValue13 = (int)(recoveredValue12);
               ((com.spire.presentation.packages.sprwyca)(arg0)).spr_u2018_ = recoveredValue13;
               return ((1 & 1) != 0);
            }
         }
      }
   }
}
