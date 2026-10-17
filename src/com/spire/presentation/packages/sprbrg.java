package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sprbrg extends sprrrg implements sprse<spriyg> {
   public List<sprvbh> spr_u203C_;
   private static final Logger spr_u201D_ = Logger.getLogger(sprbrg.class.getName());
   public List<spriyg> spr_u2031_;

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static com.spire.presentation.packages.sprbrg spr_u251E__u232B_(com.spire.presentation.packages.sprbrg arg0, com.spire.presentation.packages.sprvbh arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprvbh)(arg1)).spr_u2595__u2013_();
      com.spire.presentation.packages.spriyg recoveredValue1 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u250B__u232B_((long)(recoveredValue0));
      com.spire.presentation.packages.spriyg recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         java.util.ArrayList recoveredValue6 = new java.util.ArrayList((int)((((java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_))).size())));
         java.util.ArrayList recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         java.util.Iterator recoveredValue9 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2517__u2326_();
         java.util.Iterator recoveredValue10 = recoveredValue9;
         int recoveredValue11 = (int)(recoveredValue8);
         looprecoveredValue12: while (true) {
            boolean recoveredValue13 = ((java.util.Iterator)(recoveredValue10)).hasNext();
            if ((recoveredValue13 ? 1 : 0) == 0) {
               if (recoveredValue11 != 0) {
                  com.spire.presentation.packages.sprbrg recoveredValue18 = new com.spire.presentation.packages.sprbrg((java.util.List)((new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_))))), (java.util.List)(recoveredValue7));
                  return (com.spire.presentation.packages.sprbrg)(recoveredValue18);
               } else {
                  boolean recoveredValue19 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprbrg recoveredValue24 = new com.spire.presentation.packages.sprbrg((java.util.List)((new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_))))), (java.util.List)(recoveredValue7));
                  return (com.spire.presentation.packages.sprbrg)(recoveredValue24);
               }
            } else {
               java.lang.Object recoveredValue25 = ((java.util.Iterator)(recoveredValue10)).next();
               com.spire.presentation.packages.sprvbh recoveredValue26 = (com.spire.presentation.packages.sprvbh)((java.lang.Object)(recoveredValue25));
               com.spire.presentation.packages.sprvbh recoveredValue27 = recoveredValue26;
               long recoveredValue28 = ((com.spire.presentation.packages.sprvbh)(recoveredValue26)).spr_u2595__u2013_();
               long recoveredValue29 = ((com.spire.presentation.packages.sprvbh)(arg1)).spr_u2595__u2013_();
               int recoveredValue30 = (recoveredValue28 > recoveredValue29 ? 1 : recoveredValue28 == recoveredValue29 ? 0 : -1);
               if (recoveredValue30 != 0) {
                  boolean recoveredValue31 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(recoveredValue27));
                  int recoveredValue32 = (int)(recoveredValue11);
                  recoveredValue11 = recoveredValue32;
                  continue looprecoveredValue12;
               } else {
                  boolean recoveredValue33 = ((java.util.List)(recoveredValue7)).add((java.lang.Object)(arg1));
                  int recoveredValue34 = 1;
                  int recoveredValue35 = (int)(recoveredValue34);
                  recoveredValue11 = recoveredValue35;
                  continue looprecoveredValue12;
               }
            }
         }
      } else {
         java.util.ArrayList recoveredValue39 = new java.util.ArrayList((int)((((java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_))).size())));
         java.util.ArrayList recoveredValue40 = recoveredValue39;
         java.util.Iterator recoveredValue41 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2154__u2326_();
         java.util.Iterator recoveredValue42 = recoveredValue41;
         looprecoveredValue43: while (true) {
            boolean recoveredValue44 = ((java.util.Iterator)(recoveredValue42)).hasNext();
            if ((recoveredValue44 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbrg recoveredValue46 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue40));
               return (com.spire.presentation.packages.sprbrg)(recoveredValue46);
            } else {
               java.lang.Object recoveredValue47 = ((java.util.Iterator)(recoveredValue42)).next();
               com.spire.presentation.packages.spriyg recoveredValue48 = (com.spire.presentation.packages.spriyg)((java.lang.Object)(recoveredValue47));
               com.spire.presentation.packages.spriyg recoveredValue49 = recoveredValue48;
               long recoveredValue50 = ((com.spire.presentation.packages.spriyg)(recoveredValue48)).spr_u2595__u2013_();
               long recoveredValue51 = ((com.spire.presentation.packages.sprvbh)(arg1)).spr_u2595__u2013_();
               int recoveredValue52 = (recoveredValue50 > recoveredValue51 ? 1 : recoveredValue50 == recoveredValue51 ? 0 : -1);
               if (recoveredValue52 != 0) {
                  continue looprecoveredValue43;
               } else {
                  com.spire.presentation.packages.spriyg recoveredValue53 = com.spire.presentation.packages.spriyg.spr_u2122__u232C_((com.spire.presentation.packages.spriyg)(recoveredValue2), (com.spire.presentation.packages.sprvbh)(arg1));
                  com.spire.presentation.packages.spriyg recoveredValue54 = recoveredValue53;
                  boolean recoveredValue55 = ((java.util.List)(recoveredValue40)).add((java.lang.Object)(recoveredValue54));
                  continue looprecoveredValue43;
               }
            }
         }
      }
   }

   public static sprbrg spr_u2538__u2326_/* $VF was: spr┸⌦ */(sprbrg sprbrg, sprtbh sprtbh) {
      ArrayList arraylist = new ArrayList(sprbrg.spr_u2031_.size());
      Iterator iterator;
      Iterator iterator1 = iterator = sprbrg.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         spriyg spriyg = (spriyg)iterator.next();
         sprvbh sprvbh = sprtbh.spr_u2500__u2326_/* $VF was: spr─⌦ */(spriyg.spr_u2595__u2013_/* $VF was: spr▕– */());
         iterator1 = iterator;
         arraylist.add(spriyg.spr_u2122__u232C_/* $VF was: spr™⌬ */(spriyg, sprvbh));
      }

      return new sprbrg(arraylist);
   }

   @Override
   public Iterator<sprvbh> spr_u2339__u232B_/* $VF was: spr⌹⌫ */() {
      ArrayList arraylist = new ArrayList();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2154__u2326_/* $VF was: spr⅔⌦ */();

      while (iterator1.hasNext()) {
         sprvbh sprvbh = ((spriyg)iterator.next()).spr_u2157_/* $VF was: spr⅗ */();
         iterator1 = iterator;
         arraylist.add(sprvbh);
      }

      arraylist.addAll(this.spr_u203C_);
      return Collections.unmodifiableList(arraylist).iterator();
   }

   public static com.spire.presentation.packages.sprbrg spr_u2538__u232B_(com.spire.presentation.packages.sprbrg arg0, com.spire.presentation.packages.sprgwg arg1, com.spire.presentation.packages.sprysg arg2) throws com.spire.presentation.packages.sprtqg {
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList((int)((((java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_))).size())));
      java.util.ArrayList recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2154__u2326_();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprbrg recoveredValue11 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue4), (java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_)));
            return (com.spire.presentation.packages.sprbrg)(recoveredValue11);
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue6)).next();
            com.spire.presentation.packages.spriyg recoveredValue13 = (com.spire.presentation.packages.spriyg)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.spriyg recoveredValue14 = recoveredValue13;
            boolean recoveredValue15 = ((com.spire.presentation.packages.spriyg)(recoveredValue13)).spr_u222B__u232C_();
            if ((recoveredValue15 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spriyg recoveredValue16 = com.spire.presentation.packages.spriyg.spr_u254B__u232C_((com.spire.presentation.packages.spriyg)(recoveredValue14), (com.spire.presentation.packages.sprgwg)(arg1), (com.spire.presentation.packages.sprysg)(arg2));
               boolean recoveredValue17 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue16));
               continue looprecoveredValue7;
            } else {
               boolean recoveredValue18 = ((java.util.List)(recoveredValue4)).add((java.lang.Object)(recoveredValue14));
               continue looprecoveredValue7;
            }
         }
      }
   }

   

   public spriyg spr_u322D__u20DF__u2326_/* $VF was: spr㈭⃟⌦ */() {
      return this.spr_u2031_.get(0);
   }

   @Override
   public sprvbh spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_.get(0).spr_u2157_/* $VF was: spr⅗ */();
   }

   public spriyg spr_u250B__u232B_/* $VF was: spr┋⌫ */(long i) {
      int j;
      for (int k = j = 0; k != this.spr_u2031_.size(); k = ++j) {
         spriyg spriyg = this.spr_u2031_.get(j);
         if (i == spriyg.spr_u2595__u2013_/* $VF was: spr▕– */()) {
            return spriyg;
         }
      }

      return null;
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public Iterator<sprvbh> spr_u2517__u2326_/* $VF was: spr┗⌦ */() {
      return this.spr_u203C_.iterator();
   }

   public Iterator<spriyg> spr_u2154__u2326_/* $VF was: spr⅔⌦ */() {
      return Collections.unmodifiableList(this.spr_u2031_).iterator();
   }

   @Override
   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      int i;
      for (int k = i = 0; k != this.spr_u2031_.size(); k = i) {
         spriyg spriyg = this.spr_u2031_.get(i);
         i++;
         spriyg.spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
      }

      for (int j = i = 0; j != this.spr_u203C_.size(); j = i) {
         sprvbh sprvbh = this.spr_u203C_.get(i);
         i++;
         sprvbh.spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
      }
   }

   public spriyg spr_u233C__u232B_/* $VF was: spr⌼⌫ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = ++i) {
         spriyg spriyg = this.spr_u2031_.get(i);
         if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, spriyg.spr_u2157_/* $VF was: spr⅗ */().spr_u2326__u222C_/* $VF was: spr⌦∬ */())) {
            return spriyg;
         }
      }

      return null;
   }

   @Override
   public sprvbh spr_u2500__u2326_/* $VF was: spr─⌦ */(long i) {
      spriyg spriyg;
      if ((spriyg = this.spr_u250B__u232B_/* $VF was: spr┋⌫ */(i)) != null) {
         return spriyg.spr_u2157_/* $VF was: spr⅗ */();
      }

      int j;
      for (int k = j = 0; k != this.spr_u203C_.size(); k = ++j) {
         sprvbh sprvbh = this.spr_u203C_.get(j);
         if (i == sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()) {
            return sprvbh;
         }
      }

      return null;
   }

   @Override
   public Iterator<sprvbh> spr_u201C__u232B_/* $VF was: spr“⌫ */(long i) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u2339__u232B_/* $VF was: spr⌹⌫ */();

      while (iterator.hasNext()) {
         sprvbh sprvbh;
         if ((sprvbh = (sprvbh)iterator.next()).spr_u25A6__u232C_/* $VF was: spr▦⌬ */(i).hasNext()) {
            arraylist.add(sprvbh);
         }
      }

      return arraylist.iterator();
   }

   public static com.spire.presentation.packages.sprbrg spr_u2535__u232B_(com.spire.presentation.packages.sprbrg arg0, com.spire.presentation.packages.spriyg arg1) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_;
      int recoveredValue1 = ((java.util.List)(recoveredValue0)).size();
      int recoveredValue2 = recoveredValue1;
      long recoveredValue3 = ((com.spire.presentation.packages.spriyg)(arg1)).spr_u2595__u2013_();
      long recoveredValue4 = recoveredValue3;
      java.util.ArrayList recoveredValue6 = new java.util.ArrayList((int)(recoveredValue2));
      java.util.ArrayList recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue8);
      int recoveredValue11 = (int)(recoveredValue9);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 >= recoveredValue2) {
            if (recoveredValue10 != 0) {
               com.spire.presentation.packages.sprbrg recoveredValue16 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue7), (java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_)));
               return (com.spire.presentation.packages.sprbrg)(recoveredValue16);
            } else {
               return (com.spire.presentation.packages.sprbrg)(null);
            }
         } else {
            java.util.List recoveredValue17 = ((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_;
            java.lang.Object recoveredValue18 = ((java.util.List)(recoveredValue17)).get((int)(recoveredValue11));
            com.spire.presentation.packages.spriyg recoveredValue19 = (com.spire.presentation.packages.spriyg)((java.lang.Object)(recoveredValue18));
            com.spire.presentation.packages.spriyg recoveredValue20 = recoveredValue19;
            long recoveredValue21 = ((com.spire.presentation.packages.spriyg)(recoveredValue19)).spr_u2595__u2013_();
            int recoveredValue22 = (recoveredValue21 > recoveredValue4 ? 1 : recoveredValue21 == recoveredValue4 ? 0 : -1);
            if (recoveredValue22 != 0) {
               boolean recoveredValue23 = ((java.util.ArrayList)(recoveredValue7)).add((java.lang.Object)(recoveredValue20));
               int recoveredValue24 = recoveredValue11 + (1);
               int recoveredValue25 = (int)(recoveredValue10);
               int recoveredValue26 = (int)(recoveredValue24);
               int recoveredValue27 = (int)(recoveredValue24);
               recoveredValue10 = recoveredValue25;
               recoveredValue11 = recoveredValue26;
               recoveredValue12 = recoveredValue27;
               continue looprecoveredValue13;
            } else {
               int recoveredValue28 = 1;
               int recoveredValue29 = recoveredValue11 + (1);
               int recoveredValue30 = (int)(recoveredValue28);
               int recoveredValue31 = (int)(recoveredValue29);
               int recoveredValue32 = (int)(recoveredValue29);
               recoveredValue10 = recoveredValue30;
               recoveredValue11 = recoveredValue31;
               recoveredValue12 = recoveredValue32;
               continue looprecoveredValue13;
            }
         }
      }
   }

   public static com.spire.presentation.packages.sprbrg spr_u2582__u2326_(com.spire.presentation.packages.sprbrg arg0, com.spire.presentation.packages.spriyg arg1) {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u2031_)));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue4);
      int recoveredValue8 = (int)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((java.util.List)(recoveredValue3)).size();
         if (recoveredValue10 == recoveredValue12) {
            if (recoveredValue7 != 0) {
               com.spire.presentation.packages.sprbrg recoveredValue15 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue3), (java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_)));
               return (com.spire.presentation.packages.sprbrg)(recoveredValue15);
            } else {
               boolean recoveredValue16 = ((com.spire.presentation.packages.spriyg)(arg1)).spr_u25D0__u232C_();
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  boolean recoveredValue17 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprbrg recoveredValue20 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue3), (java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_)));
                  return (com.spire.presentation.packages.sprbrg)(recoveredValue20);
               } else {
                  if (!(recoveredValue8 == 0)) {
                     java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(("\u0005,\b#\t9F,\u0002)F,F \u0007>\u0012(\u0014m\r(\u001fm\u0012\"F,F?\u000f#\u0001m\u0012%\u00079F,\n?\u0003,\u00024F%\u0007>F\"\b("))))));
                     throw recoveredValue24;
                  }
                  ((java.util.List)(recoveredValue3)).add((int)(0), (java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprbrg recoveredValue27 = new com.spire.presentation.packages.sprbrg((java.util.List)(recoveredValue3), (java.util.List)((((com.spire.presentation.packages.sprbrg)(arg0)).spr_u203C_)));
                  return (com.spire.presentation.packages.sprbrg)(recoveredValue27);
               }
            }
         } else {
            java.lang.Object recoveredValue28 = ((java.util.List)(recoveredValue3)).get((int)(recoveredValue9));
            com.spire.presentation.packages.spriyg recoveredValue29 = (com.spire.presentation.packages.spriyg)((java.lang.Object)(recoveredValue28));
            com.spire.presentation.packages.spriyg recoveredValue30 = recoveredValue29;
            long recoveredValue31 = ((com.spire.presentation.packages.spriyg)(recoveredValue29)).spr_u2595__u2013_();
            long recoveredValue32 = ((com.spire.presentation.packages.spriyg)(arg1)).spr_u2595__u2013_();
            int recoveredValue33 = (recoveredValue31 > recoveredValue32 ? 1 : recoveredValue31 == recoveredValue32 ? 0 : -1);
            if (recoveredValue33 != 0) {
               boolean recoveredValue34 = ((com.spire.presentation.packages.spriyg)(recoveredValue30)).spr_u25D0__u232C_();
               if ((recoveredValue34 ? 1 : 0) == 0) {
                  int recoveredValue35 = recoveredValue9 + (1);
                  int recoveredValue36 = (int)(recoveredValue7);
                  int recoveredValue37 = (int)(recoveredValue8);
                  int recoveredValue38 = (int)(recoveredValue35);
                  int recoveredValue39 = (int)(recoveredValue35);
                  recoveredValue7 = recoveredValue36;
                  recoveredValue8 = recoveredValue37;
                  recoveredValue9 = recoveredValue38;
                  recoveredValue10 = recoveredValue39;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue40 = 1;
                  int recoveredValue41 = recoveredValue9 + (1);
                  int recoveredValue42 = (int)(recoveredValue7);
                  int recoveredValue43 = (int)(recoveredValue40);
                  int recoveredValue44 = (int)(recoveredValue41);
                  int recoveredValue45 = (int)(recoveredValue41);
                  recoveredValue7 = recoveredValue42;
                  recoveredValue8 = recoveredValue43;
                  recoveredValue9 = recoveredValue44;
                  recoveredValue10 = recoveredValue45;
                  continue looprecoveredValue11;
               }
            } else {
               int recoveredValue46 = 1;
               java.lang.Object recoveredValue47 = ((java.util.List)(recoveredValue3)).set((int)(recoveredValue9), (java.lang.Object)(arg1));
               boolean recoveredValue48 = ((com.spire.presentation.packages.spriyg)(recoveredValue30)).spr_u25D0__u232C_();
               if ((recoveredValue48 ? 1 : 0) == 0) {
                  int recoveredValue49 = recoveredValue9 + (1);
                  int recoveredValue50 = (int)(recoveredValue46);
                  int recoveredValue51 = (int)(recoveredValue8);
                  int recoveredValue52 = (int)(recoveredValue49);
                  int recoveredValue53 = (int)(recoveredValue49);
                  recoveredValue7 = recoveredValue50;
                  recoveredValue8 = recoveredValue51;
                  recoveredValue9 = recoveredValue52;
                  recoveredValue10 = recoveredValue53;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue54 = 1;
                  int recoveredValue55 = recoveredValue9 + (1);
                  int recoveredValue56 = (int)(recoveredValue46);
                  int recoveredValue57 = (int)(recoveredValue54);
                  int recoveredValue58 = (int)(recoveredValue55);
                  int recoveredValue59 = (int)(recoveredValue55);
                  recoveredValue7 = recoveredValue56;
                  recoveredValue8 = recoveredValue57;
                  recoveredValue9 = recoveredValue58;
                  recoveredValue10 = recoveredValue59;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   @Override
   public sprvbh spr_u2157__u222F_/* $VF was: spr⅗∯ */(byte[] abyte) {
      spriyg spriyg;
      if ((spriyg = this.spr_u233C__u232B_/* $VF was: spr⌼⌫ */(abyte)) != null) {
         return spriyg.spr_u2157_/* $VF was: spr⅗ */();
      }

      int i;
      for (int j = i = 0; j != this.spr_u203C_.size(); j = ++i) {
         sprvbh sprvbh = this.spr_u203C_.get(i);
         if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprvbh.spr_u2326__u222C_/* $VF was: spr⌦∬ */())) {
            return sprvbh;
         }
      }

      return null;
   }

   

   

   @Override
   public Iterator<spriyg> iterator() {
      return this.spr_u2154__u2326_/* $VF was: spr⅔⌦ */();
   }


    private static  List<spriyg> spr_u246B__u232B_(List<spriyg> arg0) {
        int n;
        ArrayList<spriyg> arrayList = new ArrayList<spriyg>(arg0.size());
        int n2 = n = 0;
        while (n2 != arg0.size()) {
            spriyg spriyg2 = arg0.get(n);
            if (n == 0) {
                if (!spriyg2.spr_u25D0__u232C_()) {
                    throw new IllegalArgumentException(sprplc.spr_u2156__u201C_("\r(\u001fmVm\u000b8\u00159F/\u0003m\u0007m\u000b,\u00159\u0003?F&\u00034"));
                }
            } else if (spriyg2.spr_u25D0__u232C_()) {
                throw new IllegalArgumentException(sprluda.spr_u2156__u201C_("`4rq;qh0eqi4+>e=rqf0x%n#+:n("));
            }
            arrayList.add(spriyg2);
            n2 = ++n;
        }
        return arrayList;
    }


   public sprbrg(java.util.List<com.spire.presentation.packages.spriyg> arg0) {
      java.util.List recoveredValue0 = com.spire.presentation.packages.sprbrg.spr_u246B__u232B_((java.util.List)(arg0));
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList();
      this((java.util.List<com.spire.presentation.packages.spriyg>)(recoveredValue0), (java.util.List<com.spire.presentation.packages.sprvbh>)(recoveredValue2));
      return;
   }

   private sprbrg(java.util.List<com.spire.presentation.packages.spriyg> arg0, java.util.List<com.spire.presentation.packages.sprvbh> arg1) {
      super();
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.spriyg>)(arg0);
      this.spr_u203C_ = (java.util.List<com.spire.presentation.packages.sprvbh>)(arg1);
      return;
   }

   public sprbrg(byte[] arg0, com.spire.presentation.packages.sprrk arg1) throws java.io.IOException, com.spire.presentation.packages.sprtqg {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      this((java.io.InputStream)(recoveredValue1), (com.spire.presentation.packages.sprrk)(arg1));
      return;
   }

   public sprbrg(java.io.InputStream arg0, com.spire.presentation.packages.sprrk arg1) throws java.io.IOException, com.spire.presentation.packages.sprtqg {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u2031_ = (java.util.List<com.spire.presentation.packages.spriyg>)(recoveredValue1);
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      this.spr_u203C_ = (java.util.List<com.spire.presentation.packages.sprvbh>)(recoveredValue3);
      com.spire.presentation.packages.sprmam recoveredValue4 = com.spire.presentation.packages.sprmam.spr_uFE3C__u2476_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprmam recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprmam)(recoveredValue4)).spr_u257A__u2476_();
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 == 5) {
         com.spire.presentation.packages.sprtzl recoveredValue8 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
         com.spire.presentation.packages.sprkfm recoveredValue9 = (com.spire.presentation.packages.sprkfm)((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sprkfm recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprmam recoveredValue11 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprmam)(recoveredValue11)).spr_u2121__u246B_();
            if (recoveredValue13 != 61) {
               com.spire.presentation.packages.sprmhm recoveredValue14 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
               com.spire.presentation.packages.sprmhm recoveredValue15 = recoveredValue14;
               java.util.List recoveredValue16 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
               java.util.List recoveredValue17 = recoveredValue16;
               java.util.ArrayList recoveredValue19 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue20 = recoveredValue19;
               java.util.ArrayList recoveredValue22 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue23 = recoveredValue22;
               java.util.ArrayList recoveredValue25 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue26 = recoveredValue25;
               com.spire.presentation.packages.sprbrg.spr_u2532__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5), (java.util.List)(recoveredValue20), (java.util.List)(recoveredValue23), (java.util.List)(recoveredValue26));
               java.util.List recoveredValue27 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
               com.spire.presentation.packages.spriyg recoveredValue32 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue10), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)(recoveredValue10)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue15), (java.util.List)(recoveredValue17), (java.util.List)(recoveredValue20), (java.util.List)(recoveredValue23), (java.util.List)(recoveredValue26), (com.spire.presentation.packages.sprrk)(arg1)))));
               boolean recoveredValue33 = ((java.util.List)(recoveredValue27)).add((java.lang.Object)(recoveredValue32));
               looprecoveredValue34: while (true) {
                  int recoveredValue35 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                  if (recoveredValue35 == 7) {
                     com.spire.presentation.packages.sprpam recoveredValue88;
                     com.spire.presentation.packages.sprmhm recoveredValue89;
                     java.util.List recoveredValue90;
                     tryExitrecoveredValue36: {
               tryExitrecoveredValue37: {
               try {
                        int recoveredValue38 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                        if (recoveredValue38 != 7) {
                           com.spire.presentation.packages.sprtzl recoveredValue39 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                           com.spire.presentation.packages.sprpam recoveredValue40 = (com.spire.presentation.packages.sprpam)((java.lang.Object)(recoveredValue39));
                           com.spire.presentation.packages.sprpam recoveredValue41 = recoveredValue40;
                           com.spire.presentation.packages.sprmhm recoveredValue42 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                           com.spire.presentation.packages.sprmhm recoveredValue43 = recoveredValue42;
                           java.util.List recoveredValue44 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                           java.util.List recoveredValue45 = recoveredValue44;
                           java.util.List recoveredValue46 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u203C_;
                           com.spire.presentation.packages.sprvbh recoveredValue48 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)(recoveredValue41), (com.spire.presentation.packages.sprmhm)(recoveredValue43), (java.util.List)(recoveredValue45), (com.spire.presentation.packages.sprrk)(arg1));
                           boolean recoveredValue49 = ((java.util.List)(recoveredValue46)).add((java.lang.Object)(recoveredValue48));
                           recoveredValue88 = (com.spire.presentation.packages.sprpam)(recoveredValue41);
               recoveredValue89 = (com.spire.presentation.packages.sprmhm)(recoveredValue43);
               recoveredValue90 = (java.util.List)(recoveredValue45);
                           break tryExitrecoveredValue37;
                        } else {
                           com.spire.presentation.packages.sprtzl recoveredValue51 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                           com.spire.presentation.packages.sprwem recoveredValue52 = (com.spire.presentation.packages.sprwem)((java.lang.Object)(recoveredValue51));
                           com.spire.presentation.packages.sprwem recoveredValue53 = recoveredValue52;
                           com.spire.presentation.packages.sprmam recoveredValue54 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                           looprecoveredValue55: while (true) {
                              int recoveredValue56 = ((com.spire.presentation.packages.sprmam)(recoveredValue54)).spr_u2121__u246B_();
                              if (recoveredValue56 != 61) {
                                 com.spire.presentation.packages.sprmhm recoveredValue57 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                 com.spire.presentation.packages.sprmhm recoveredValue58 = recoveredValue57;
                                 java.util.List recoveredValue59 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                 java.util.List recoveredValue60 = recoveredValue59;
                                 java.util.List recoveredValue61 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
                                 com.spire.presentation.packages.spriyg recoveredValue66 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue53), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprwem)(recoveredValue53)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue58), (java.util.List)(recoveredValue60), (com.spire.presentation.packages.sprrk)(arg1)))));
                                 boolean recoveredValue67 = ((java.util.List)(recoveredValue61)).add((java.lang.Object)(recoveredValue66));
                                 
                                 break tryExitrecoveredValue36;
                              } else {
                                 com.spire.presentation.packages.sprtzl recoveredValue69 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                                 com.spire.presentation.packages.sprmam recoveredValue70 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                                 recoveredValue54 = recoveredValue70;
                                 continue looprecoveredValue55;
                              }
                           }
                        }
                     } catch (java.io.EOFException recoveredValue71) {
                        throw recoveredValue71;
                     } catch (com.spire.presentation.packages.sprlgm recoveredValue72) {
                        throw recoveredValue72;
                     } catch (java.io.IOException recoveredValue73) {
                        java.util.logging.Logger recoveredValue74 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                        java.util.logging.Level recoveredValue75 = java.util.logging.Level.FINE;
                        boolean recoveredValue76 = ((java.util.logging.Logger)(recoveredValue74)).isLoggable((java.util.logging.Level)(recoveredValue75));
                        if ((recoveredValue76 ? 1 : 0) == 0) {
                           
                           break tryExitrecoveredValue36;
                        } else {
                           java.util.logging.Logger recoveredValue78 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                           java.lang.StringBuilder recoveredValue80 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue81 = ">\r$\u0016=\u000f#\u0001m\u0013#\r#\t:\bm\u00158\u0004&\u00034\\m";
                           java.lang.String recoveredValue82 = com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
                           java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue80)).insert((int)(0), (java.lang.String)(recoveredValue82));
                           java.lang.String recoveredValue84 = ((java.io.IOException)(recoveredValue73)).getMessage();
                           java.lang.StringBuilder recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue83)).append((java.lang.String)(recoveredValue84));
                           java.lang.String recoveredValue86 = ((java.lang.StringBuilder)(recoveredValue85)).toString();
                           ((java.util.logging.Logger)(recoveredValue78)).fine((java.lang.String)(recoveredValue86));
                           
                           break tryExitrecoveredValue36;
                        }
                     }
                     }
                     continue looprecoveredValue34;
               
                     }
                     continue looprecoveredValue34;
                  } else {
                     int recoveredValue91 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                     if (recoveredValue91 != 14) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprpam recoveredValue144;
                        com.spire.presentation.packages.sprmhm recoveredValue145;
                        java.util.List recoveredValue146;
                        tryExitrecoveredValue92: {
                  tryExitrecoveredValue93: {
                  try {
                           int recoveredValue94 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                           if (recoveredValue94 != 7) {
                              com.spire.presentation.packages.sprtzl recoveredValue95 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                              com.spire.presentation.packages.sprpam recoveredValue96 = (com.spire.presentation.packages.sprpam)((java.lang.Object)(recoveredValue95));
                              com.spire.presentation.packages.sprpam recoveredValue97 = recoveredValue96;
                              com.spire.presentation.packages.sprmhm recoveredValue98 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                              com.spire.presentation.packages.sprmhm recoveredValue99 = recoveredValue98;
                              java.util.List recoveredValue100 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                              java.util.List recoveredValue101 = recoveredValue100;
                              java.util.List recoveredValue102 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u203C_;
                              com.spire.presentation.packages.sprvbh recoveredValue104 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)(recoveredValue97), (com.spire.presentation.packages.sprmhm)(recoveredValue99), (java.util.List)(recoveredValue101), (com.spire.presentation.packages.sprrk)(arg1));
                              boolean recoveredValue105 = ((java.util.List)(recoveredValue102)).add((java.lang.Object)(recoveredValue104));
                              recoveredValue144 = (com.spire.presentation.packages.sprpam)(recoveredValue97);
                  recoveredValue145 = (com.spire.presentation.packages.sprmhm)(recoveredValue99);
                  recoveredValue146 = (java.util.List)(recoveredValue101);
                              break tryExitrecoveredValue93;
                           } else {
                              com.spire.presentation.packages.sprtzl recoveredValue107 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                              com.spire.presentation.packages.sprwem recoveredValue108 = (com.spire.presentation.packages.sprwem)((java.lang.Object)(recoveredValue107));
                              com.spire.presentation.packages.sprwem recoveredValue109 = recoveredValue108;
                              com.spire.presentation.packages.sprmam recoveredValue110 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                              looprecoveredValue111: while (true) {
                                 int recoveredValue112 = ((com.spire.presentation.packages.sprmam)(recoveredValue110)).spr_u2121__u246B_();
                                 if (recoveredValue112 != 61) {
                                    com.spire.presentation.packages.sprmhm recoveredValue113 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                    com.spire.presentation.packages.sprmhm recoveredValue114 = recoveredValue113;
                                    java.util.List recoveredValue115 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                    java.util.List recoveredValue116 = recoveredValue115;
                                    java.util.List recoveredValue117 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
                                    com.spire.presentation.packages.spriyg recoveredValue122 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue109), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprwem)(recoveredValue109)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue114), (java.util.List)(recoveredValue116), (com.spire.presentation.packages.sprrk)(arg1)))));
                                    boolean recoveredValue123 = ((java.util.List)(recoveredValue117)).add((java.lang.Object)(recoveredValue122));
                                    
                                    break tryExitrecoveredValue92;
                                 } else {
                                    com.spire.presentation.packages.sprtzl recoveredValue125 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                                    com.spire.presentation.packages.sprmam recoveredValue126 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                                    recoveredValue110 = recoveredValue126;
                                    continue looprecoveredValue111;
                                 }
                              }
                           }
                        } catch (java.io.EOFException recoveredValue127) {
                           throw recoveredValue127;
                        } catch (com.spire.presentation.packages.sprlgm recoveredValue128) {
                           throw recoveredValue128;
                        } catch (java.io.IOException recoveredValue129) {
                           java.util.logging.Logger recoveredValue130 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                           java.util.logging.Level recoveredValue131 = java.util.logging.Level.FINE;
                           boolean recoveredValue132 = ((java.util.logging.Logger)(recoveredValue130)).isLoggable((java.util.logging.Level)(recoveredValue131));
                           if ((recoveredValue132 ? 1 : 0) == 0) {
                              
                              break tryExitrecoveredValue92;
                           } else {
                              java.util.logging.Logger recoveredValue134 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                              java.lang.StringBuilder recoveredValue136 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue137 = ">\r$\u0016=\u000f#\u0001m\u0013#\r#\t:\bm\u00158\u0004&\u00034\\m";
                              java.lang.String recoveredValue138 = com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(recoveredValue137));
                              java.lang.StringBuilder recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue136)).insert((int)(0), (java.lang.String)(recoveredValue138));
                              java.lang.String recoveredValue140 = ((java.io.IOException)(recoveredValue129)).getMessage();
                              java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue139)).append((java.lang.String)(recoveredValue140));
                              java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
                              ((java.util.logging.Logger)(recoveredValue134)).fine((java.lang.String)(recoveredValue142));
                              
                              break tryExitrecoveredValue92;
                           }
                        }
                        }
                        continue looprecoveredValue34;
                  
                        }
                        continue looprecoveredValue34;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprtzl recoveredValue147 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
               com.spire.presentation.packages.sprmam recoveredValue148 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
               recoveredValue11 = recoveredValue148;
               continue looprecoveredValue12;
            }
         }
      } else {
         if (!(recoveredValue7 == 7)) {
            java.io.IOException recoveredValue158 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprluda.spr_u2156__u201C_((java.lang.String)(("\"n2y4\u007fq`4rqy8e6+5d4x?,%+\"\u007f0y%+&b%cqx4h#n%+:n(+%j61q\u007f0lq;)"))))))))).append((java.lang.String)((java.lang.Integer.toHexString((int)(recoveredValue7)))))))).toString())));
            throw recoveredValue158;
         }
         com.spire.presentation.packages.sprtzl recoveredValue159 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
         com.spire.presentation.packages.sprkfm recoveredValue160 = (com.spire.presentation.packages.sprkfm)((java.lang.Object)(recoveredValue159));
         com.spire.presentation.packages.sprkfm recoveredValue161 = recoveredValue160;
         com.spire.presentation.packages.sprmam recoveredValue162 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
         looprecoveredValue163: while (true) {
            int recoveredValue164 = ((com.spire.presentation.packages.sprmam)(recoveredValue162)).spr_u2121__u246B_();
            if (recoveredValue164 != 61) {
               com.spire.presentation.packages.sprmhm recoveredValue165 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
               com.spire.presentation.packages.sprmhm recoveredValue166 = recoveredValue165;
               java.util.List recoveredValue167 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
               java.util.List recoveredValue168 = recoveredValue167;
               java.util.ArrayList recoveredValue170 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue171 = recoveredValue170;
               java.util.ArrayList recoveredValue173 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue174 = recoveredValue173;
               java.util.ArrayList recoveredValue176 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue177 = recoveredValue176;
               com.spire.presentation.packages.sprbrg.spr_u2532__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5), (java.util.List)(recoveredValue171), (java.util.List)(recoveredValue174), (java.util.List)(recoveredValue177));
               java.util.List recoveredValue178 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
               com.spire.presentation.packages.spriyg recoveredValue183 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue161), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprkfm)(recoveredValue161)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue166), (java.util.List)(recoveredValue168), (java.util.List)(recoveredValue171), (java.util.List)(recoveredValue174), (java.util.List)(recoveredValue177), (com.spire.presentation.packages.sprrk)(arg1)))));
               boolean recoveredValue184 = ((java.util.List)(recoveredValue178)).add((java.lang.Object)(recoveredValue183));
               looprecoveredValue185: while (true) {
                  int recoveredValue186 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                  if (recoveredValue186 == 7) {
                     com.spire.presentation.packages.sprpam recoveredValue239;
                     com.spire.presentation.packages.sprmhm recoveredValue240;
                     java.util.List recoveredValue241;
                     tryExitrecoveredValue187: {
               tryExitrecoveredValue188: {
               try {
                        int recoveredValue189 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                        if (recoveredValue189 != 7) {
                           com.spire.presentation.packages.sprtzl recoveredValue190 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                           com.spire.presentation.packages.sprpam recoveredValue191 = (com.spire.presentation.packages.sprpam)((java.lang.Object)(recoveredValue190));
                           com.spire.presentation.packages.sprpam recoveredValue192 = recoveredValue191;
                           com.spire.presentation.packages.sprmhm recoveredValue193 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                           com.spire.presentation.packages.sprmhm recoveredValue194 = recoveredValue193;
                           java.util.List recoveredValue195 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                           java.util.List recoveredValue196 = recoveredValue195;
                           java.util.List recoveredValue197 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u203C_;
                           com.spire.presentation.packages.sprvbh recoveredValue199 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)(recoveredValue192), (com.spire.presentation.packages.sprmhm)(recoveredValue194), (java.util.List)(recoveredValue196), (com.spire.presentation.packages.sprrk)(arg1));
                           boolean recoveredValue200 = ((java.util.List)(recoveredValue197)).add((java.lang.Object)(recoveredValue199));
                           recoveredValue239 = (com.spire.presentation.packages.sprpam)(recoveredValue192);
               recoveredValue240 = (com.spire.presentation.packages.sprmhm)(recoveredValue194);
               recoveredValue241 = (java.util.List)(recoveredValue196);
                           break tryExitrecoveredValue188;
                        } else {
                           com.spire.presentation.packages.sprtzl recoveredValue202 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                           com.spire.presentation.packages.sprwem recoveredValue203 = (com.spire.presentation.packages.sprwem)((java.lang.Object)(recoveredValue202));
                           com.spire.presentation.packages.sprwem recoveredValue204 = recoveredValue203;
                           com.spire.presentation.packages.sprmam recoveredValue205 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                           looprecoveredValue206: while (true) {
                              int recoveredValue207 = ((com.spire.presentation.packages.sprmam)(recoveredValue205)).spr_u2121__u246B_();
                              if (recoveredValue207 != 61) {
                                 com.spire.presentation.packages.sprmhm recoveredValue208 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                 com.spire.presentation.packages.sprmhm recoveredValue209 = recoveredValue208;
                                 java.util.List recoveredValue210 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                 java.util.List recoveredValue211 = recoveredValue210;
                                 java.util.List recoveredValue212 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
                                 com.spire.presentation.packages.spriyg recoveredValue217 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue204), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprwem)(recoveredValue204)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue209), (java.util.List)(recoveredValue211), (com.spire.presentation.packages.sprrk)(arg1)))));
                                 boolean recoveredValue218 = ((java.util.List)(recoveredValue212)).add((java.lang.Object)(recoveredValue217));
                                 
                                 break tryExitrecoveredValue187;
                              } else {
                                 com.spire.presentation.packages.sprtzl recoveredValue220 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                                 com.spire.presentation.packages.sprmam recoveredValue221 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                                 recoveredValue205 = recoveredValue221;
                                 continue looprecoveredValue206;
                              }
                           }
                        }
                     } catch (java.io.EOFException recoveredValue222) {
                        throw recoveredValue222;
                     } catch (com.spire.presentation.packages.sprlgm recoveredValue223) {
                        throw recoveredValue223;
                     } catch (java.io.IOException recoveredValue224) {
                        java.util.logging.Logger recoveredValue225 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                        java.util.logging.Level recoveredValue226 = java.util.logging.Level.FINE;
                        boolean recoveredValue227 = ((java.util.logging.Logger)(recoveredValue225)).isLoggable((java.util.logging.Level)(recoveredValue226));
                        if ((recoveredValue227 ? 1 : 0) == 0) {
                           
                           break tryExitrecoveredValue187;
                        } else {
                           java.util.logging.Logger recoveredValue229 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                           java.lang.StringBuilder recoveredValue231 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue232 = ">\r$\u0016=\u000f#\u0001m\u0013#\r#\t:\bm\u00158\u0004&\u00034\\m";
                           java.lang.String recoveredValue233 = com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(recoveredValue232));
                           java.lang.StringBuilder recoveredValue234 = ((java.lang.StringBuilder)(recoveredValue231)).insert((int)(0), (java.lang.String)(recoveredValue233));
                           java.lang.String recoveredValue235 = ((java.io.IOException)(recoveredValue224)).getMessage();
                           java.lang.StringBuilder recoveredValue236 = ((java.lang.StringBuilder)(recoveredValue234)).append((java.lang.String)(recoveredValue235));
                           java.lang.String recoveredValue237 = ((java.lang.StringBuilder)(recoveredValue236)).toString();
                           ((java.util.logging.Logger)(recoveredValue229)).fine((java.lang.String)(recoveredValue237));
                           
                           break tryExitrecoveredValue187;
                        }
                     }
                     }
                     continue looprecoveredValue185;
               
                     }
                     continue looprecoveredValue185;
                  } else {
                     int recoveredValue242 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                     if (recoveredValue242 != 14) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprpam recoveredValue295;
                        com.spire.presentation.packages.sprmhm recoveredValue296;
                        java.util.List recoveredValue297;
                        tryExitrecoveredValue243: {
                  tryExitrecoveredValue244: {
                  try {
                           int recoveredValue245 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2121__u246B_();
                           if (recoveredValue245 != 7) {
                              com.spire.presentation.packages.sprtzl recoveredValue246 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                              com.spire.presentation.packages.sprpam recoveredValue247 = (com.spire.presentation.packages.sprpam)((java.lang.Object)(recoveredValue246));
                              com.spire.presentation.packages.sprpam recoveredValue248 = recoveredValue247;
                              com.spire.presentation.packages.sprmhm recoveredValue249 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                              com.spire.presentation.packages.sprmhm recoveredValue250 = recoveredValue249;
                              java.util.List recoveredValue251 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                              java.util.List recoveredValue252 = recoveredValue251;
                              java.util.List recoveredValue253 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u203C_;
                              com.spire.presentation.packages.sprvbh recoveredValue255 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)(recoveredValue248), (com.spire.presentation.packages.sprmhm)(recoveredValue250), (java.util.List)(recoveredValue252), (com.spire.presentation.packages.sprrk)(arg1));
                              boolean recoveredValue256 = ((java.util.List)(recoveredValue253)).add((java.lang.Object)(recoveredValue255));
                              recoveredValue295 = (com.spire.presentation.packages.sprpam)(recoveredValue248);
                  recoveredValue296 = (com.spire.presentation.packages.sprmhm)(recoveredValue250);
                  recoveredValue297 = (java.util.List)(recoveredValue252);
                              break tryExitrecoveredValue244;
                           } else {
                              com.spire.presentation.packages.sprtzl recoveredValue258 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                              com.spire.presentation.packages.sprwem recoveredValue259 = (com.spire.presentation.packages.sprwem)((java.lang.Object)(recoveredValue258));
                              com.spire.presentation.packages.sprwem recoveredValue260 = recoveredValue259;
                              com.spire.presentation.packages.sprmam recoveredValue261 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                              looprecoveredValue262: while (true) {
                                 int recoveredValue263 = ((com.spire.presentation.packages.sprmam)(recoveredValue261)).spr_u2121__u246B_();
                                 if (recoveredValue263 != 61) {
                                    com.spire.presentation.packages.sprmhm recoveredValue264 = com.spire.presentation.packages.sprbrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                    com.spire.presentation.packages.sprmhm recoveredValue265 = recoveredValue264;
                                    java.util.List recoveredValue266 = com.spire.presentation.packages.sprbrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(recoveredValue5));
                                    java.util.List recoveredValue267 = recoveredValue266;
                                    java.util.List recoveredValue268 = ((com.spire.presentation.packages.sprbrg)(this)).spr_u2031_;
                                    com.spire.presentation.packages.spriyg recoveredValue273 = new com.spire.presentation.packages.spriyg((com.spire.presentation.packages.sprkfm)(recoveredValue260), (com.spire.presentation.packages.sprvbh)((new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((((com.spire.presentation.packages.sprwem)(recoveredValue260)).spr_u2504__u2326_())), (com.spire.presentation.packages.sprmhm)(recoveredValue265), (java.util.List)(recoveredValue267), (com.spire.presentation.packages.sprrk)(arg1)))));
                                    boolean recoveredValue274 = ((java.util.List)(recoveredValue268)).add((java.lang.Object)(recoveredValue273));
                                    
                                    break tryExitrecoveredValue243;
                                 } else {
                                    com.spire.presentation.packages.sprtzl recoveredValue276 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
                                    com.spire.presentation.packages.sprmam recoveredValue277 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
                                    recoveredValue261 = recoveredValue277;
                                    continue looprecoveredValue262;
                                 }
                              }
                           }
                        } catch (java.io.EOFException recoveredValue278) {
                           throw recoveredValue278;
                        } catch (com.spire.presentation.packages.sprlgm recoveredValue279) {
                           throw recoveredValue279;
                        } catch (java.io.IOException recoveredValue280) {
                           java.util.logging.Logger recoveredValue281 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                           java.util.logging.Level recoveredValue282 = java.util.logging.Level.FINE;
                           boolean recoveredValue283 = ((java.util.logging.Logger)(recoveredValue281)).isLoggable((java.util.logging.Level)(recoveredValue282));
                           if ((recoveredValue283 ? 1 : 0) == 0) {
                              
                              break tryExitrecoveredValue243;
                           } else {
                              java.util.logging.Logger recoveredValue285 = com.spire.presentation.packages.sprbrg.spr_u201D_;
                              java.lang.StringBuilder recoveredValue287 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue288 = ">\r$\u0016=\u000f#\u0001m\u0013#\r#\t:\bm\u00158\u0004&\u00034\\m";
                              java.lang.String recoveredValue289 = com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                              java.lang.StringBuilder recoveredValue290 = ((java.lang.StringBuilder)(recoveredValue287)).insert((int)(0), (java.lang.String)(recoveredValue289));
                              java.lang.String recoveredValue291 = ((java.io.IOException)(recoveredValue280)).getMessage();
                              java.lang.StringBuilder recoveredValue292 = ((java.lang.StringBuilder)(recoveredValue290)).append((java.lang.String)(recoveredValue291));
                              java.lang.String recoveredValue293 = ((java.lang.StringBuilder)(recoveredValue292)).toString();
                              ((java.util.logging.Logger)(recoveredValue285)).fine((java.lang.String)(recoveredValue293));
                              
                              break tryExitrecoveredValue243;
                           }
                        }
                        }
                        continue looprecoveredValue185;
                  
                        }
                        continue looprecoveredValue185;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprtzl recoveredValue298 = ((com.spire.presentation.packages.sprmam)(recoveredValue5)).spr_u2446__u2476_();
               com.spire.presentation.packages.sprmam recoveredValue299 = (com.spire.presentation.packages.sprmam)(recoveredValue5);
               recoveredValue162 = recoveredValue299;
               continue looprecoveredValue163;
            }
         }
      }
   }
}
