package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;

public class sprnkq extends sprxjq {
   private String spr_u2026_ = "{0}_{1}";
   public static final String spr_u203C_ = "cmap";
   private Hashtable<String, ArrayList> spr_u201D_ = new Hashtable<>();
   public static final String spr_u2031_ = "cmap";

   public sprqpq spr_u232D__u252C_/* $VF was: spr⌭┬ */() {
      this.spr_u251A__u252E_/* $VF was: spr┚┮ */();
      ArrayList arraylist = new ArrayList();
      boolean a = false;
      Iterator iterator = this.spr_u201D_.keySet().iterator();
      boolean flag1;

      ArrayList arraylist1;
      while (true) {
         if (!iterator.hasNext()) {
            arraylist1 = arraylist;
            break;
         }

         String s = (String)iterator.next();
         Iterator iterator1 = this.spr_u201D_.get(s).iterator();

         while (true) {
            if (!iterator1.hasNext()) {
               flag1 = a;
               break;
            }

            sprqpq ax;
            boolean flag2;
            label67:
            switch ((ax = ((sprhqq)iterator1.next()).spr_u203C_).spr_u2524__u252E_/* $VF was: spr┤┮ */()) {
               case 0:

                  switch (ax.spr_u21A0__u252D_/* $VF was: spr↠┭ */()) {
                     case 4:

                        arraylist.add(0, ax);
                        flag2 = a;
                        break label67;
                     default:
                        sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, ax);
                        flag2 = a;
                        break label67;
                  }
               case 2:
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, ax);
                  flag2 = a;
                  break;
               case 3:
                  if ((ax.spr_u21A0__u252D_/* $VF was: spr↠┭ */() & 65535) == 0) {
                     flag2 = true;
                     arraylist.add(0, ax);
                     a = true;
                     break;
                  } else if ((ax.spr_u21A0__u252D_/* $VF was: spr↠┭ */() & 65535) == 1) {
                     flag2 = a;
                     sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, ax);
                     break;
                  } else if ((ax.spr_u21A0__u252D_/* $VF was: spr↠┭ */() & 65535) == 10) {
                     arraylist.add(0, ax);
                     a = true;
                  }
               case 1:
               default:
                  flag2 = a;
            }

            if (flag2) {
               flag1 = a;
               break;
            }
         }

         if (flag1) {
            arraylist1 = arraylist;
            break;
         }
      }

      return arraylist1.size() > 0 ? (sprqpq)arraylist.get(0) : null;
   }

   public sprqpq[] spr_u257F__u252C_/* $VF was: spr╿┬ */(int i, int j) {
      this.spr_u251A__u252E_/* $VF was: spr┚┮ */();
      String a = this.spr_u250D__u252C_/* $VF was: spr┍┬ */(i, j);
      if (!this.spr_u201D_.containsKey(a)) {
         sprqpq[] asprqpq2 = new sprqpq[0];
         boolean flag = true;
         return asprqpq2;
      }

      ArrayList arraylist1 = this.spr_u201D_.get(a);
      sprhqq[] asprhqq2 = new sprhqq[0];
      boolean flag2 = true;
      Object[] ax;
      sprhqq[] asprhqq1 = new sprhqq[(ax = arraylist1.toArray(asprhqq2)).length];
      boolean flag1 = true;
      sprhqq[] asprhqq = asprhqq1;

      int axx;
      for (int j1 = axx = 0; j1 < ax.length; j1 = axx) {
         int i2 = axx;
         sprhqq sprhqq = (sprhqq)ax[axx];
         axx++;
         asprhqq[i2] = sprhqq;
      }

      ArrayList arraylist = new ArrayList();
      Object[] aobject1 = asprhqq;
      int l = asprhqq.length;

      int axxx;
      for (int k1 = axxx = 0; k1 < l; k1 = axxx) {
         sprhqq sprhqq = (sprhqq)aobject1[axxx];
         axxx++;
         sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, sprhqq.spr_u203C_);
      }

      sprqpq[] asprqpq3 = new sprqpq[0];
      flag2 = true;
      aobject1 = arraylist.toArray(asprqpq3);
      sprqpq[] asprqpq1 = new sprqpq[ax.length];
      flag1 = true;
      sprqpq[] asprqpq = asprqpq1;

      for (int l1 = axxx = 0; l1 < aobject1.length; l1 = axxx) {
         int j2 = axxx;
         sprqpq sprqpq = (sprqpq)aobject1[axxx];
         axxx++;
         asprqpq[j2] = sprqpq;
      }

      return asprqpq;
   }

   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2019__u252D_(com.spire.presentation.packages.sprinq arg0) {
      super.spr_u2019__u252D_((com.spire.presentation.packages.sprinq)(arg0));
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u2447__u252E_();
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         tryExitrecoveredValue1: {
   try {
            long recoveredValue2 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u257B__u00A7_();
            long recoveredValue3 = (recoveredValue2 & 4294967295L);
            ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue3));
            
            break tryExitrecoveredValue1;
         } catch (java.lang.Exception recoveredValue5) {
            ((java.lang.Exception)(recoveredValue5)).printStackTrace();
            
            break tryExitrecoveredValue1;
         }
         }
         tryExitrecoveredValue7: {
   try {
            int recoveredValue8 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
            
            break tryExitrecoveredValue7;
         } catch (java.lang.Exception recoveredValue10) {
            ((java.lang.Exception)(recoveredValue10)).printStackTrace();
            
            break tryExitrecoveredValue7;
         }
         }
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue22;
         tryExitrecoveredValue14: {
   try {
            int recoveredValue15 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
            int recoveredValue16 = (recoveredValue15 & 65535);
            int recoveredValue17 = recoveredValue16;
            recoveredValue13 = (int)(recoveredValue17);
            recoveredValue22 = (int)(recoveredValue17);
            break tryExitrecoveredValue14;
         } catch (java.lang.Exception recoveredValue19) {
            int recoveredValue20 = recoveredValue13;
            ((java.lang.Exception)(recoveredValue19)).printStackTrace();
            recoveredValue22 = (int)(recoveredValue20);
            break tryExitrecoveredValue14;
         }
         }
         int recoveredValue23 = 0;
         int recoveredValue24 = (int)(recoveredValue23);
         int recoveredValue25 = (int)(0);
         looprecoveredValue26: while (true) {
            int recoveredValue27 = (recoveredValue22 & 65535);
            if (recoveredValue25 >= recoveredValue27) {
               return;
            } else {
               int recoveredValue28 = 0;
               int recoveredValue29 = (int)(recoveredValue28);
               int recoveredValue38;
               tryExitrecoveredValue30: {
         try {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                  int recoveredValue32 = (recoveredValue31 & 65535);
                  int recoveredValue33 = recoveredValue32;
                  recoveredValue29 = (int)(recoveredValue33);
                  recoveredValue38 = (int)(recoveredValue33);
                  break tryExitrecoveredValue30;
               } catch (java.lang.Exception recoveredValue35) {
                  int recoveredValue36 = recoveredValue29;
                  ((java.lang.Exception)(recoveredValue35)).printStackTrace();
                  recoveredValue38 = (int)(recoveredValue36);
                  break tryExitrecoveredValue30;
               }
               }
               int recoveredValue39 = 0;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue49;
               tryExitrecoveredValue41: {
         try {
                  int recoveredValue42 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                  int recoveredValue43 = (recoveredValue42 & 65535);
                  int recoveredValue44 = recoveredValue43;
                  recoveredValue40 = (int)(recoveredValue44);
                  recoveredValue49 = (int)(recoveredValue44);
                  break tryExitrecoveredValue41;
               } catch (java.lang.Exception recoveredValue46) {
                  int recoveredValue47 = recoveredValue40;
                  ((java.lang.Exception)(recoveredValue46)).printStackTrace();
                  recoveredValue49 = (int)(recoveredValue47);
                  break tryExitrecoveredValue41;
               }
               }
               long recoveredValue50 = 0L;
               long recoveredValue51 = (long)(recoveredValue50);
               long recoveredValue60;
               tryExitrecoveredValue52: {
         try {
                  long recoveredValue53 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u00AC__u2518_();
                  long recoveredValue54 = (recoveredValue53 & 4294967295L);
                  long recoveredValue55 = recoveredValue54;
                  recoveredValue51 = (long)(recoveredValue55);
                  recoveredValue60 = (long)(recoveredValue55);
                  break tryExitrecoveredValue52;
               } catch (java.lang.Exception recoveredValue57) {
                  long recoveredValue58 = recoveredValue51;
                  ((java.lang.Exception)(recoveredValue57)).printStackTrace();
                  recoveredValue60 = (long)(recoveredValue58);
                  break tryExitrecoveredValue52;
               }
               }
               long recoveredValue61 = 0L;
               long recoveredValue62 = (long)(recoveredValue61);
               long recoveredValue70;
               tryExitrecoveredValue63: {
         try {
                  long recoveredValue64 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
                  long recoveredValue65 = recoveredValue64;
                  recoveredValue62 = (long)(recoveredValue65);
                  recoveredValue70 = (long)(recoveredValue65);
                  break tryExitrecoveredValue63;
               } catch (java.lang.Exception recoveredValue67) {
                  long recoveredValue68 = recoveredValue62;
                  ((java.lang.Exception)(recoveredValue67)).printStackTrace();
                  recoveredValue70 = (long)(recoveredValue68);
                  break tryExitrecoveredValue63;
               }
               }
               tryExitrecoveredValue71: {
         try {
                  long recoveredValue72 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u257B__u00A7_();
                  long recoveredValue73 = (recoveredValue72 & 4294967295L);
                  long recoveredValue74 = (recoveredValue60 & 4294967295L);
                  long recoveredValue75 = (recoveredValue73 + recoveredValue74);
                  ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue75));
                  
                  break tryExitrecoveredValue71;
               } catch (java.lang.Exception recoveredValue77) {
                  ((java.lang.Exception)(recoveredValue77)).printStackTrace();
                  
                  break tryExitrecoveredValue71;
               }
               }
               int recoveredValue79 = 0;
               int recoveredValue80 = (int)(recoveredValue79);
               int recoveredValue89;
               int recoveredValue90;
               tryExitrecoveredValue81: {
         try {
                  int recoveredValue82 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                  int recoveredValue83 = (recoveredValue82 & 65535);
                  int recoveredValue84 = recoveredValue83;
                  recoveredValue80 = (int)(recoveredValue84);
                  recoveredValue89 = (int)(recoveredValue84);
         recoveredValue90 = (int)(recoveredValue84);
                  break tryExitrecoveredValue81;
               } catch (java.lang.Exception recoveredValue86) {
                  int recoveredValue87 = recoveredValue80;
                  ((java.lang.Exception)(recoveredValue86)).printStackTrace();
                  recoveredValue89 = (int)(recoveredValue87);
         recoveredValue90 = (int)(recoveredValue87);
                  break tryExitrecoveredValue81;
               }
               }
               int recoveredValue91 = (recoveredValue90 & 65535);
               joinrecoveredValue92: {
         if (recoveredValue91 <= 6) {
                  
                  break joinrecoveredValue92;
               } else {
                  tryExitrecoveredValue94: {
            try {
                     int recoveredValue95 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                     
                     break tryExitrecoveredValue94;
                  } catch (java.lang.Exception recoveredValue97) {
                     ((java.lang.Exception)(recoveredValue97)).printStackTrace();
                     
                     break tryExitrecoveredValue94;
                  }
                  }
                  
                  break joinrecoveredValue92;
               }
               }
               java.lang.Object recoveredValue100 = null;
               com.spire.presentation.packages.sprqpq recoveredValue131;
               com.spire.presentation.packages.sprqpq recoveredValue132;
               joinrecoveredValue101: {
         switch ((int)(recoveredValue89)) {
                  case 0: {
                  com.spire.presentation.packages.sprbqq recoveredValue103 = new com.spire.presentation.packages.sprbqq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprbqq recoveredValue104 = recoveredValue103;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue104);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue103);
                  break joinrecoveredValue101;
                  }
                  case 1: case 3: case 5: case 7: case 9: case 11: default: {
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)((com.spire.presentation.packages.sprqpq)(recoveredValue100));
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)((com.spire.presentation.packages.sprqpq)(recoveredValue100));
                  break joinrecoveredValue101;
                  }
                  case 2: {
                  com.spire.presentation.packages.sprcrq recoveredValue108 = new com.spire.presentation.packages.sprcrq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprcrq recoveredValue109 = recoveredValue108;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue109);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue108);
                  break joinrecoveredValue101;
                  }
                  case 4: {
                  com.spire.presentation.packages.sprwuq recoveredValue112 = new com.spire.presentation.packages.sprwuq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprwuq recoveredValue113 = recoveredValue112;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue113);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue112);
                  break joinrecoveredValue101;
                  }
                  case 6: {
                  com.spire.presentation.packages.sprhmq recoveredValue116 = new com.spire.presentation.packages.sprhmq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprhmq recoveredValue117 = recoveredValue116;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue117);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue116);
                  break joinrecoveredValue101;
                  }
                  case 8: {
                  com.spire.presentation.packages.sprznq recoveredValue120 = new com.spire.presentation.packages.sprznq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprznq recoveredValue121 = recoveredValue120;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue121);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue120);
                  break joinrecoveredValue101;
                  }
                  case 10: {
                  com.spire.presentation.packages.sprytq recoveredValue124 = new com.spire.presentation.packages.sprytq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.sprytq recoveredValue125 = recoveredValue124;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue125);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue124);
                  break joinrecoveredValue101;
                  }
                  case 12: {
                  com.spire.presentation.packages.spryoq recoveredValue128 = new com.spire.presentation.packages.spryoq((int)(recoveredValue38), (int)(recoveredValue49));
                  com.spire.presentation.packages.spryoq recoveredValue129 = recoveredValue128;
                  recoveredValue131 = (com.spire.presentation.packages.sprqpq)(recoveredValue129);
         recoveredValue132 = (com.spire.presentation.packages.sprqpq)(recoveredValue129);
                  break joinrecoveredValue101;
                  }
               }
               }
               joinrecoveredValue133: {
         if (recoveredValue132 == null) {
                  
                  break joinrecoveredValue133;
               } else {
                  ((com.spire.presentation.packages.sprqpq)(recoveredValue131)).spr_u2547__u252E_((com.spire.presentation.packages.sprinq)(arg0));
                  com.spire.presentation.packages.sprhqq recoveredValue137 = new com.spire.presentation.packages.sprhqq((int)(recoveredValue38), (int)(recoveredValue49), (int)(((recoveredValue89 & 65535))));
                  com.spire.presentation.packages.sprhqq recoveredValue138 = recoveredValue137;
                  ((com.spire.presentation.packages.sprhqq)(recoveredValue138)).spr_u203C_ = recoveredValue131;
                  java.lang.String recoveredValue139 = this.spr_u250D__u252C_((int)(recoveredValue38), (int)(recoveredValue49));
                  java.lang.String recoveredValue140 = recoveredValue139;
                  java.util.Hashtable recoveredValue141 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u201D_;
                  boolean recoveredValue142 = ((java.util.Hashtable)(recoveredValue141)).containsKey((java.lang.Object)(recoveredValue140));
                  joinrecoveredValue143: {
            if ((recoveredValue142 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue143;
                  } else {
                     java.util.Hashtable recoveredValue145 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u201D_;
                     java.util.ArrayList recoveredValue147 = new java.util.ArrayList();
                     java.lang.Object recoveredValue148 = ((java.util.Hashtable)(recoveredValue145)).put((java.lang.Object)(recoveredValue140), (java.lang.Object)(recoveredValue147));
                     
                     break joinrecoveredValue143;
                  }
                  }
                  java.util.Hashtable recoveredValue150 = ((com.spire.presentation.packages.sprnkq)(this)).spr_u201D_;
                  java.lang.Object recoveredValue151 = ((java.util.Hashtable)(recoveredValue150)).get((java.lang.Object)(recoveredValue140));
                  java.util.ArrayList recoveredValue152 = (java.util.ArrayList)((java.lang.Object)(recoveredValue151));
                  int recoveredValue153 = com.spire.presentation.packages.sprovja.spr_u25D0__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue152), (java.lang.Object)(recoveredValue138));
                  
                  break joinrecoveredValue133;
               }
               }
               tryExitrecoveredValue155: {
         try {
                  ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue70));
                  
                  break tryExitrecoveredValue155;
               } catch (java.lang.Exception recoveredValue157) {
                  ((java.lang.Exception)(recoveredValue157)).printStackTrace();
                  
                  break tryExitrecoveredValue155;
               }
               }
               int recoveredValue159 = recoveredValue24 + (1);
               int recoveredValue160 = (int)(recoveredValue159);
               int recoveredValue161 = (int)(recoveredValue159);
               recoveredValue24 = recoveredValue160;
               recoveredValue25 = recoveredValue161;
               continue looprecoveredValue26;
            }
         }
      }
   }

   public sprnkq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprpdja sprpdja = new sprpdja();

         sprpdja sprpdjax;
         try {
            sprmnq sprmnq = new sprmnq(sprpdja, true);

            try {
               ArrayList arraylist = new ArrayList();
               ArrayList arraylist1 = new ArrayList();
               Iterator a;
               Iterator iterator3 = a = this.spr_u201D_.keySet().iterator();

               while (iterator3.hasNext()) {
                  String ax = (String)a.next();
                  iterator3 = a;
                  arraylist1.add(ax);
               }

               Collections.sort(arraylist1);

               for (Object __recoveredObject348 : arraylist1) { String s1 = (String)__recoveredObject348;
                  Iterator ax;
                  Iterator iterator2 = ax = this.spr_u201D_.get(s1).iterator();

                  while (iterator2.hasNext()) {
                     sprhqq axx = (sprhqq)ax.next();
                     iterator2 = ax;
                     sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, axx);
                  }
               }

               sprhqq[] asprhqq3 = new sprhqq[0];
               boolean flag1 = true;
               Object[] aobject;
               sprhqq[] asprhqq2 = new sprhqq[(aobject = arraylist.toArray(asprhqq3)).length];
               boolean flag = true;
               sprhqq[] asprhqq = asprhqq2;

               int l;
               for (int i1 = l = 0; i1 < aobject.length; i1 = l) {
                  int l1 = l;
                  sprhqq sprhqqxx = (sprhqq)aobject[l];
                  l++;
                  asprhqq[l1] = sprhqqxx;
               }

               sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
               sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(asprhqq.length);
               l = 0;
               sprhqq[] asprhqq1 = asprhqq;
               int i = asprhqq1.length;

               int ax;
               for (int j1 = ax = 0; j1 < i; j1 = ax) {
                  sprhqq axx = asprhqq1[ax];
                  axx.spr_u2534__u252C_/* $VF was: spr┴┬ */();
                  sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(axx.spr_u201D_);
                  sprmnq.spr_u251B__u2517_/* $VF was: spr┛┗ */(axx.spr_u2018_);
                  long k = 4 + asprhqq.length * 8 + l;
                  sprmnq.spr_u2121__u251A_/* $VF was: spr℡┚ */(k);
                  long i2 = axx.spr_u2031_ & 4294967295L;
                  ax++;
                  l += (int)i2;
               }

               asprhqq1 = asprhqq;
               i = asprhqq.length;

               for (int k1 = ax = 0; k1 < i; k1 = ax) {
                  sprhqq sprhqq = asprhqq1[ax];
                  ax++;
                  sprmnq.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprhqq.spr_u2026_);
               }

               this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(sprmnq, sprpdja, abyte, along, along1);
            } catch (Throwable throwable) {
               sprmnq.dispose();
               throw throwable;
            }

            sprpdjax = sprpdja;
            sprmnq.dispose();
         } catch (Throwable throwable1) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            throw throwable1;
         }

         sprpdjax.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      } else {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      }
   }

   public sprnkq(sprxsq sprxsq) {
      super(sprxsq);
      this.spr_u2158__u252D_/* $VF was: spr⅘┭ */(0, 3, 4);
      this.spr_u2158__u252D_/* $VF was: spr⅘┭ */(1, 0, 4);
      this.spr_u2158__u252D_/* $VF was: spr⅘┭ */(3, 1, 4);
   }

   public void spr_u2511__u252E_/* $VF was: spr┑┮ */(int i, int j) {
      Iterator a;
      for (String s : this.spr_u201D_.keySet()) {
         for (Iterator iterator1 = a = this.spr_u201D_.get(s).iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprhqq)a.next()).spr_u203C_.spr_u2511__u252E_/* $VF was: spr┑┮ */(i, j);
         }
      }
   }

   private void spr_u2158__u252D_(int platformId, int platformSpecificId, int format) {
      sprhqq a = new sprhqq(platformId, platformSpecificId, format);
      String a__local439_14 = this.spr_u250D__u252C_(platformId, platformSpecificId);
      if (!this.spr_u201D_.containsKey(a__local439_14)) {
         this.spr_u201D_.put(a__local439_14, new ArrayList());
      }

      sprovja.spr_u25D0__u2444__uFEFF__u2014_((ArrayList)this.spr_u201D_.get(a__local439_14), a__local439_14);
   }

   private String spr_u250D__u252C_(int platformID, int platformSpecificID) {
      String var10000 = this.spr_u2026_;
      Object[] var10001 = new Object[2];
      boolean var10003 = true;
      var10001[0] = platformID;
      var10001[1] = platformSpecificID;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_(var10000, var10001);
   }
}
