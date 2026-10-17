package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprryg implements sprse<sprtbh> {
   private List<Long> spr_u201D_;
   private Map<Long, sprtbh> spr_u2031_ ;

   public static com.spire.presentation.packages.sprryg spr_u2545__u2326_(com.spire.presentation.packages.sprryg arg0, com.spire.presentation.packages.sprtbh arg1) {
      com.spire.presentation.packages.sprvbh recoveredValue0 = ((com.spire.presentation.packages.sprtbh)(arg1)).spr_u2157_();
      long recoveredValue1 = ((com.spire.presentation.packages.sprvbh)(recoveredValue0)).spr_u2595__u2013_();
      java.lang.Long recoveredValue2 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue1));
      java.lang.Long recoveredValue3 = recoveredValue2;
      java.util.Map recoveredValue4 = ((com.spire.presentation.packages.sprryg)(arg0)).spr_u2031_;
      boolean recoveredValue5 = ((java.util.Map)(recoveredValue4)).containsKey((java.lang.Object)(recoveredValue3));
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxan.spr_u2156__u201C_((java.lang.String)((",\u0012\u0003\u0011\n\u001e\u001b\u0014\u0000\u0013O\u001c\u0003\u000f\n\u001c\u000b\u0004O\u001e\u0000\u0013\u001b\u001c\u0006\u0013\u001c]\u000e]\u0004\u0018\u0016]\u0018\u0014\u001b\u0015O\u001cO\u0016\n\u0004&9O\u001b\u0000\u000fO\t\u0007\u0018O\r\u000e\u000e\u001c\u0018\u000b]\u0006\u0013O\u000f\u0006\u0013\bS"))))));
         throw recoveredValue9;
      }
      java.util.HashMap recoveredValue12 = new java.util.HashMap((java.util.Map)((((com.spire.presentation.packages.sprryg)(arg0)).spr_u2031_)));
      java.util.HashMap recoveredValue13 = recoveredValue12;
      java.util.ArrayList recoveredValue16 = new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprryg)(arg0)).spr_u201D_)));
      java.util.ArrayList recoveredValue17 = recoveredValue16;
      java.lang.Object recoveredValue18 = ((java.util.Map)(recoveredValue13)).put((java.lang.Object)(recoveredValue3), (java.lang.Object)(arg1));
      boolean recoveredValue19 = ((java.util.List)(recoveredValue17)).add((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprryg recoveredValue21 = new com.spire.presentation.packages.sprryg((java.util.Map)(recoveredValue13), (java.util.List)(recoveredValue17));
      return (com.spire.presentation.packages.sprryg)(recoveredValue21);
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprjah sprjah = com.spire.presentation.packages.sprjah.spr_u252B__u232C_/* $VF was: spr┫⌬ */(outputstream);

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         this.spr_u2031_.get(iterator.next()).spr_u251C__u2023_/* $VF was: spr├‣ */(sprjah);
      }
   }

   public Iterator<sprtbh> spr_u222D__u232B_/* $VF was: spr∭⌫ */(String s) {
      return this.spr_u2519__u232B_/* $VF was: spr┙⌫ */(s, false, false);
   }

   public sprtbh spr_u2446__u2326_/* $VF was: spr⑆⌦ */(byte[] abyte) {
      Iterator iterator = this.spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         sprtbh sprtbh;
         if ((sprtbh = (sprtbh)iterator.next()).spr_u2157__u222F_/* $VF was: spr⅗∯ */(abyte) != null) {
            return sprtbh;
         }
      }

      return null;
   }

   

   public sprtbh spr_u2503__u232B_/* $VF was: spr┃⌫ */(long i) {
      Long olong = sprtwe.spr_u06E9__u222C_/* $VF was: spr۩∬ */(i);
      if (this.spr_u2031_.containsKey(olong)) {
         return this.spr_u2031_.get(olong);
      }

      Iterator iterator = this.spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         sprtbh sprtbh;
         if ((sprtbh = (sprtbh)iterator.next()).spr_u2500__u2326_/* $VF was: spr─⌦ */(i) != null) {
            return sprtbh;
         }
      }

      return null;
   }

   public static com.spire.presentation.packages.sprryg spr_u253B__u232B_(com.spire.presentation.packages.sprryg arg0, com.spire.presentation.packages.sprtbh arg1) {
      com.spire.presentation.packages.sprvbh recoveredValue0 = ((com.spire.presentation.packages.sprtbh)(arg1)).spr_u2157_();
      long recoveredValue1 = ((com.spire.presentation.packages.sprvbh)(recoveredValue0)).spr_u2595__u2013_();
      java.lang.Long recoveredValue2 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue1));
      java.lang.Long recoveredValue3 = recoveredValue2;
      java.util.Map recoveredValue4 = ((com.spire.presentation.packages.sprryg)(arg0)).spr_u2031_;
      boolean recoveredValue5 = ((java.util.Map)(recoveredValue4)).containsKey((java.lang.Object)(recoveredValue3));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdcka.spr_u2156__u201C_((java.lang.String)(("e&J%C*R I'\u0006-I,UiH&RiE&H=G HiGiM,_iQ R!\u0006(\u0006\"C0o\r\u0006/I;\u0006=N,\u00069G:U,BiO'\u0006;O'Ag"))))));
         throw recoveredValue9;
      }
      java.util.HashMap recoveredValue12 = new java.util.HashMap((java.util.Map)((((com.spire.presentation.packages.sprryg)(arg0)).spr_u2031_)));
      java.util.HashMap recoveredValue13 = recoveredValue12;
      java.util.ArrayList recoveredValue16 = new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprryg)(arg0)).spr_u201D_)));
      java.util.ArrayList recoveredValue17 = recoveredValue16;
      java.lang.Object recoveredValue18 = ((java.util.Map)(recoveredValue13)).remove((java.lang.Object)(recoveredValue3));
      int recoveredValue19 = 0;
      int recoveredValue20 = (int)(recoveredValue19);
      int recoveredValue21 = (int)(recoveredValue19);
      looprecoveredValue22: while (true) {
         int recoveredValue23 = ((java.util.List)(recoveredValue17)).size();
         if (recoveredValue21 >= recoveredValue23) {
            com.spire.presentation.packages.sprryg recoveredValue25 = new com.spire.presentation.packages.sprryg((java.util.Map)(recoveredValue13), (java.util.List)(recoveredValue17));
            return (com.spire.presentation.packages.sprryg)(recoveredValue25);
         } else {
            java.lang.Object recoveredValue26 = ((java.util.List)(recoveredValue17)).get((int)(recoveredValue20));
            java.lang.Long recoveredValue27 = (java.lang.Long)((java.lang.Object)(recoveredValue26));
            long recoveredValue28 = ((java.lang.Long)(recoveredValue27)).longValue();
            long recoveredValue29 = ((java.lang.Long)(recoveredValue3)).longValue();
            int recoveredValue30 = (recoveredValue28 > recoveredValue29 ? 1 : recoveredValue28 == recoveredValue29 ? 0 : -1);
            if (recoveredValue30 != 0) {
               int recoveredValue31 = recoveredValue20 + (1);
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue20 = recoveredValue32;
               recoveredValue21 = recoveredValue33;
               continue looprecoveredValue22;
            } else {
               java.lang.Object recoveredValue34 = ((java.util.List)(recoveredValue17)).remove((int)(recoveredValue20));
               com.spire.presentation.packages.sprryg recoveredValue36 = new com.spire.presentation.packages.sprryg((java.util.Map)(recoveredValue13), (java.util.List)(recoveredValue17));
               return (com.spire.presentation.packages.sprryg)(recoveredValue36);
            }
         }
      }
   }

   public Iterator<sprtbh> spr_u258D__u2326_/* $VF was: spr▍⌦ */() {
      return this.spr_u2031_.values().iterator();
   }

   @Override
   public Iterator<sprtbh> iterator() {
      return new spryah<>(this.spr_u201D_, this.spr_u2031_);
   }

   public sprvbh spr_u2500__u2326_/* $VF was: spr─⌦ */(long i) {
      Iterator iterator = this.spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         sprvbh sprvbh;
         if ((sprvbh = ((sprtbh)iterator.next()).spr_u2500__u2326_/* $VF was: spr─⌦ */(i)) != null) {
            return sprvbh;
         }
      }

      return null;
   }

   public Iterator<sprtbh> spr_u2543__u2326_/* $VF was: spr╃⌦ */(String s, boolean i) {
      return this.spr_u2519__u232B_/* $VF was: spr┙⌫ */(s, (boolean)i, false);
   }

   

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   public boolean spr_u2507__u232B_/* $VF was: spr┇⌫ */(long i) {
      return this.spr_u2500__u2326_/* $VF was: spr─⌦ */(i) != null;
   }

   

   public Iterator<sprtbh> spr_u2519__u232B_/* $VF was: spr┙⌫ */(String s, boolean i, boolean j) {
      Iterator iterator = this.spr_u258D__u2326_/* $VF was: spr▍⌦ */();
      ArrayList arraylist = new ArrayList();
      if (j) {
         s = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s);
      }

      while (iterator.hasNext()) {
         sprtbh sprtbh;
         Iterator iterator1 = (sprtbh = (sprtbh)iterator.next()).spr_u2157_/* $VF was: spr⅗ */().spr_u2580__u232B_/* $VF was: spr▀⌫ */();

         while (iterator1.hasNext()) {
            String s1 = (String)iterator1.next();
            if (j) {
               s1 = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s1);
            }

            if (i) {
               if (s1.indexOf(s) >= 0) {
                  arraylist.add(sprtbh);
               }
            } else if (s1.equals(s)) {
               arraylist.add(sprtbh);
            }
         }
      }

      return arraylist.iterator();
   }

   public sprvbh spr_u2157__u222F_/* $VF was: spr⅗∯ */(byte[] abyte) {
      Iterator iterator = this.spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         sprvbh sprvbh;
         if ((sprvbh = ((sprtbh)iterator.next()).spr_u2157__u222F_/* $VF was: spr⅗∯ */(abyte)) != null) {
            return sprvbh;
         }
      }

      return null;
   }

   public Iterator<sprvbh> spr_u201C__u232B_/* $VF was: spr“⌫ */(long i) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         Iterator iterator1;
         Iterator iterator2 = iterator1 = ((sprtbh)iterator.next()).spr_u201C__u232B_/* $VF was: spr“⌫ */(i);

         while (iterator2.hasNext()) {
            iterator2 = iterator1;
            arraylist.add(iterator1.next());
         }
      }

      return arraylist.iterator();
   }

   public boolean spr_u244A__u232B_/* $VF was: spr⑊⌫ */(byte[] abyte) {
      return this.spr_u2157__u222F_/* $VF was: spr⅗∯ */(abyte) != null;
   }


   public sprryg(java.util.Collection<com.spire.presentation.packages.sprtbh> arg0) {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = (java.util.Map<java.lang.Long, com.spire.presentation.packages.sprtbh>)(recoveredValue1);
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      this.spr_u201D_ = (java.util.List<java.lang.Long>)(recoveredValue3);
      java.util.Iterator recoveredValue4 = ((java.util.Collection)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprtbh recoveredValue10 = (com.spire.presentation.packages.sprtbh)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprtbh recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprvbh recoveredValue12 = ((com.spire.presentation.packages.sprtbh)(recoveredValue10)).spr_u2157_();
            long recoveredValue13 = ((com.spire.presentation.packages.sprvbh)(recoveredValue12)).spr_u2595__u2013_();
            java.lang.Long recoveredValue14 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue13));
            java.lang.Long recoveredValue15 = recoveredValue14;
            java.util.Map recoveredValue16 = ((com.spire.presentation.packages.sprryg)(this)).spr_u2031_;
            java.lang.Object recoveredValue17 = ((java.util.Map)(recoveredValue16)).put((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue11));
            java.util.List recoveredValue18 = ((com.spire.presentation.packages.sprryg)(this)).spr_u201D_;
            boolean recoveredValue19 = ((java.util.List)(recoveredValue18)).add((java.lang.Object)(recoveredValue15));
            java.util.Iterator recoveredValue20 = (java.util.Iterator)(recoveredValue5);
            recoveredValue6 = recoveredValue20;
            continue looprecoveredValue7;
         }
      }
   }

   private sprryg(java.util.Map<java.lang.Long, com.spire.presentation.packages.sprtbh> arg0, java.util.List<java.lang.Long> arg1) {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = (java.util.Map<java.lang.Long, com.spire.presentation.packages.sprtbh>)(recoveredValue1);
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      this.spr_u201D_ = (java.util.List<java.lang.Long>)(recoveredValue3);
      this.spr_u2031_ = (java.util.Map<java.lang.Long, com.spire.presentation.packages.sprtbh>)(arg0);
      this.spr_u201D_ = (java.util.List<java.lang.Long>)(arg1);
      return;
   }

   public sprryg(java.io.InputStream arg0, com.spire.presentation.packages.sprrk arg1) throws java.io.IOException, com.spire.presentation.packages.sprtqg {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = (java.util.Map<java.lang.Long, com.spire.presentation.packages.sprtbh>)(recoveredValue1);
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      this.spr_u201D_ = (java.util.List<java.lang.Long>)(recoveredValue3);
      com.spire.presentation.packages.sprqug recoveredValue5 = new com.spire.presentation.packages.sprqug((java.io.InputStream)(arg0), (com.spire.presentation.packages.sprrk)(arg1));
      com.spire.presentation.packages.sprqug recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         com.spire.presentation.packages.sprqug recoveredValue8 = (com.spire.presentation.packages.sprqug)(recoveredValue6);
         looprecoveredValue9: while (true) {
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprqug)(recoveredValue8)).spr_u203C__u232B_();
            java.lang.Object recoveredValue11 = recoveredValue10;
            if (recoveredValue10 == null) {
               return;
            } else {
               boolean recoveredValue12 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.packages.sprttg);
               if ((recoveredValue12 ? 1 : 0) != 0) {
                  continue looprecoveredValue7;
               } else {
                  boolean recoveredValue13 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.packages.sprpug);
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     boolean recoveredValue14 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.packages.sprtbh);
                     if (!((recoveredValue14 ? 1 : 0) != 0)) {
                        com.spire.presentation.packages.sprtqg recoveredValue25 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue11)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprxan.spr_u2156__u201C_((java.lang.String)(("O\u001b\u0000\b\u0001\u0019O\n\u0007\u0018\u001d\u0018O-(-?\b\r\u0011\u0006\u001e$\u0018\u0016/\u0006\u0013\b]\n\u0005\u001f\u0018\f\t\n\u0019"))))))))).toString())));
                        throw recoveredValue25;
                     }
                     com.spire.presentation.packages.sprtbh recoveredValue26 = (com.spire.presentation.packages.sprtbh)((java.lang.Object)(recoveredValue11));
                     com.spire.presentation.packages.sprtbh recoveredValue27 = recoveredValue26;
                     com.spire.presentation.packages.sprvbh recoveredValue28 = ((com.spire.presentation.packages.sprtbh)(recoveredValue26)).spr_u2157_();
                     long recoveredValue29 = ((com.spire.presentation.packages.sprvbh)(recoveredValue28)).spr_u2595__u2013_();
                     java.lang.Long recoveredValue30 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue29));
                     java.lang.Long recoveredValue31 = recoveredValue30;
                     java.util.Map recoveredValue32 = ((com.spire.presentation.packages.sprryg)(this)).spr_u2031_;
                     java.lang.Object recoveredValue33 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue31), (java.lang.Object)(recoveredValue27));
                     java.util.List recoveredValue34 = ((com.spire.presentation.packages.sprryg)(this)).spr_u201D_;
                     boolean recoveredValue35 = ((java.util.List)(recoveredValue34)).add((java.lang.Object)(recoveredValue31));
                     com.spire.presentation.packages.sprqug recoveredValue36 = (com.spire.presentation.packages.sprqug)(recoveredValue6);
                     recoveredValue8 = recoveredValue36;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprqug recoveredValue37 = (com.spire.presentation.packages.sprqug)(recoveredValue6);
                     recoveredValue8 = recoveredValue37;
                     continue looprecoveredValue9;
                  }
               }
            }
         }
      }
   }

   public sprryg(byte[] arg0, com.spire.presentation.packages.sprrk arg1) throws java.io.IOException, com.spire.presentation.packages.sprtqg {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      this((java.io.InputStream)(recoveredValue1), (com.spire.presentation.packages.sprrk)(arg1));
      return;
   }
}
