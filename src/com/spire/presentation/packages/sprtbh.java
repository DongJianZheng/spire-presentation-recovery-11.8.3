package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sprtbh extends sprrrg implements sprse<sprvbh> {
   private static final Logger spr_u201D_ = Logger.getLogger(sprtbh.class.getName());
   public List<sprvbh> spr_u2031_;

   public static sprvbh spr_u251D__u2326_/* $VF was: spr┝⌦ */(sprmam sprmam, sprrk sprrk) throws IOException, sprtqg {
      try {
         sprifm sprifm = spr_u2595__u2326_/* $VF was: spr▕⌦ */(sprmam);
         sprmhm sprmhm = spr_u2541__u232B_/* $VF was: spr╁⌫ */(sprmam);
         List list = spr_u2444__u2326_/* $VF was: spr⑄⌦ */(sprmam);
         return new sprvbh(sprifm, sprmhm, list, sprrk);
      } catch (EOFException eofexception) {
         throw eofexception;
      } catch (sprlgm sprlgm) {
         throw sprlgm;
      } catch (IOException ioexception) {
         if (spr_u201D_.isLoggable(Level.FINE)) {
            spr_u201D_.fine(
               new StringBuilder().insert(0, sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\"`9y g.)<g\"g&~'):|+b,ps)")).append(ioexception.getMessage()).toString()
            );
         }

         return null;
      }
   }

   @Override
   public Iterator<sprvbh> spr_u2339__u232B_/* $VF was: spr⌹⌫ */() {
      return Collections.unmodifiableList(this.spr_u2031_).iterator();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static sprifm spr_u2595__u2326_/* $VF was: spr▕⌦ */(sprmam sprmam) throws IOException {
      sprtzl sprtzl;
      if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof sprifm)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004z\u0014l\u0001q\u0012`\u0014pQd\u0010w\u001aq\u00054\u0018zQg\u0005f\u0014u\u001c.Q"))
               .append(sprtzl)
               .toString()
         );
      } else {
         return (sprifm)sprtzl;
      }
   }

   public static sprtbh spr_u2449__u2326_/* $VF was: spr⑉⌦ */(sprtbh sprtbh, sprvbh sprvbh) {
      int i = sprtbh.spr_u2031_.size();
      long j = sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */();
      ArrayList arraylist = new ArrayList(i);
      boolean flag = false;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         sprvbh sprvbhx;
         if ((sprvbhx = sprtbh.spr_u2031_.get(k)).spr_u2595__u2013_/* $VF was: spr▕– */() == j) {
            flag = true;
         } else {
            arraylist.add(sprvbhx);
         }
      }

      return !flag ? null : new sprtbh(arraylist);
   }

   @Override
   public Iterator<sprvbh> spr_u201C__u232B_/* $VF was: spr“⌫ */(long i) {
      ArrayList arraylist = new ArrayList();

      int j;
      for (int k = j = 0; k != this.spr_u2031_.size(); k = ++j) {
         sprvbh sprvbh;
         if ((sprvbh = this.spr_u2031_.get(j)).spr_u25A6__u232C_/* $VF was: spr▦⌬ */(i).hasNext()) {
            arraylist.add(sprvbh);
         }
      }

      return arraylist.iterator();
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public byte[] spr_u2593__u203B_/* $VF was: spr▓※ */(boolean i) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      this.spr_u2103__u2046_/* $VF was: spr℃⁆ */(bytearrayoutputstream, (boolean)i);
      return bytearrayoutputstream.toByteArray();
   }

   @Override
   public sprvbh spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_.get(0);
   }

   public sprtbh(List<sprvbh> list) {
      this.spr_u2031_ = spr_u246B__u232B_/* $VF was: spr⑫⌫ */(list);
   }

   @Override
   public Iterator<sprvbh> iterator() {
      return this.spr_u2339__u232B_/* $VF was: spr⌹⌫ */();
   }

   @Override
   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      this.spr_u2103__u2046_/* $VF was: spr℃⁆ */(outputstream, false);
   }

   public static com.spire.presentation.packages.sprtbh spr_u25D1__u2326_(com.spire.presentation.packages.sprtbh arg0, com.spire.presentation.packages.sprtbh arg1, boolean arg2, boolean arg3) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprvbh recoveredValue0 = ((com.spire.presentation.packages.sprtbh)(arg0)).spr_u2157_();
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvbh)(recoveredValue0)).spr_u2326__u222C_();
      com.spire.presentation.packages.sprvbh recoveredValue2 = ((com.spire.presentation.packages.sprtbh)(arg1)).spr_u2157_();
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprvbh)(recoveredValue2)).spr_u2326__u222C_();
      boolean recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue1), (byte[])(recoveredValue3));
      if (!((recoveredValue4 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlyy.spr_u2156__u201C_((java.lang.String)(("\nh'g&}id,{.lij,{=`/`*h=l:)>`=aim o/l;`'niy;`$h;pib,p:'"))))));
         throw recoveredValue8;
      }
      java.util.HashSet recoveredValue10 = new java.util.HashSet();
      java.util.HashSet recoveredValue11 = recoveredValue10;
      java.util.Iterator recoveredValue12 = ((com.spire.presentation.packages.sprtbh)(arg1)).iterator();
      java.util.Iterator recoveredValue13 = recoveredValue12;
      java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue12);
      looprecoveredValue15: while (true) {
         boolean recoveredValue16 = ((java.util.Iterator)(recoveredValue14)).hasNext();
         if ((recoveredValue16 ? 1 : 0) == 0) {
            java.util.ArrayList recoveredValue18 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue19 = recoveredValue18;
            java.util.Iterator recoveredValue20 = ((com.spire.presentation.packages.sprtbh)(arg0)).iterator();
            java.util.Iterator recoveredValue21 = recoveredValue20;
            looprecoveredValue22: while (true) {
               boolean recoveredValue23 = ((java.util.Iterator)(recoveredValue21)).hasNext();
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  java.util.Iterator recoveredValue24 = ((java.util.Set)(recoveredValue11)).iterator();
                  java.util.Iterator recoveredValue25 = recoveredValue24;
                  java.util.Iterator recoveredValue26 = (java.util.Iterator)(recoveredValue24);
                  looprecoveredValue27: while (true) {
                     boolean recoveredValue28 = ((java.util.Iterator)(recoveredValue26)).hasNext();
                     if ((recoveredValue28 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprtbh recoveredValue30 = new com.spire.presentation.packages.sprtbh((java.util.List)(recoveredValue19));
                        return (com.spire.presentation.packages.sprtbh)(recoveredValue30);
                     } else {
                        java.lang.Object recoveredValue31 = ((java.util.Iterator)(recoveredValue25)).next();
                        java.lang.Long recoveredValue32 = (java.lang.Long)((java.lang.Object)(recoveredValue31));
                        java.lang.Long recoveredValue33 = recoveredValue32;
                        long recoveredValue34 = ((java.lang.Long)(recoveredValue33)).longValue();
                        com.spire.presentation.packages.sprvbh recoveredValue35 = ((com.spire.presentation.packages.sprtbh)(arg1)).spr_u2500__u2326_((long)(recoveredValue34));
                        boolean recoveredValue36 = ((java.util.List)(recoveredValue19)).add((java.lang.Object)(recoveredValue35));
                        java.util.Iterator recoveredValue37 = (java.util.Iterator)(recoveredValue25);
                        recoveredValue26 = recoveredValue37;
                        continue looprecoveredValue27;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue38 = ((java.util.Iterator)(recoveredValue21)).next();
                  com.spire.presentation.packages.sprvbh recoveredValue39 = (com.spire.presentation.packages.sprvbh)((java.lang.Object)(recoveredValue38));
                  com.spire.presentation.packages.sprvbh recoveredValue40 = recoveredValue39;
                  long recoveredValue41 = ((com.spire.presentation.packages.sprvbh)(recoveredValue40)).spr_u2595__u2013_();
                  com.spire.presentation.packages.sprvbh recoveredValue42 = ((com.spire.presentation.packages.sprtbh)(arg1)).spr_u2500__u2326_((long)(recoveredValue41));
                  com.spire.presentation.packages.sprvbh recoveredValue43 = recoveredValue42;
                  if (recoveredValue42 == null) {
                     boolean recoveredValue44 = ((java.util.List)(recoveredValue19)).add((java.lang.Object)(recoveredValue40));
                     continue looprecoveredValue22;
                  } else {
                     com.spire.presentation.packages.sprvbh recoveredValue45 = com.spire.presentation.packages.sprvbh.spr_u2553__u232B_((com.spire.presentation.packages.sprvbh)(recoveredValue40), (com.spire.presentation.packages.sprvbh)(recoveredValue43), (boolean)(arg2), (boolean)(arg3));
                     boolean recoveredValue46 = ((java.util.List)(recoveredValue19)).add((java.lang.Object)(recoveredValue45));
                     long recoveredValue47 = ((com.spire.presentation.packages.sprvbh)(recoveredValue40)).spr_u2595__u2013_();
                     java.lang.Long recoveredValue48 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue47));
                     boolean recoveredValue49 = ((java.util.Set)(recoveredValue11)).remove((java.lang.Object)(recoveredValue48));
                     continue looprecoveredValue22;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue50 = ((java.util.Iterator)(recoveredValue13)).next();
            com.spire.presentation.packages.sprvbh recoveredValue51 = (com.spire.presentation.packages.sprvbh)((java.lang.Object)(recoveredValue50));
            com.spire.presentation.packages.sprvbh recoveredValue52 = recoveredValue51;
            long recoveredValue53 = ((com.spire.presentation.packages.sprvbh)(recoveredValue52)).spr_u2595__u2013_();
            java.lang.Long recoveredValue54 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(recoveredValue53));
            boolean recoveredValue55 = ((java.util.Set)(recoveredValue11)).add((java.lang.Object)(recoveredValue54));
            java.util.Iterator recoveredValue56 = (java.util.Iterator)(recoveredValue13);
            recoveredValue14 = recoveredValue56;
            continue looprecoveredValue15;
         }
      }
   }

   @Override
   public sprvbh spr_u2500__u2326_/* $VF was: spr─⌦ */(long i) {
      int j;
      for (int k = j = 0; k != this.spr_u2031_.size(); k = ++j) {
         sprvbh sprvbh = this.spr_u2031_.get(j);
         if (i == sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()) {
            return sprvbh;
         }
      }

      return null;
   }

   public static sprtbh spr_u251A__u2326_/* $VF was: spr┚⌦ */(sprtbh sprtbh, sprvbh sprvbh) {
      ArrayList arraylist = new ArrayList<>(sprtbh.spr_u2031_);
      boolean flag = false;
      boolean flag1 = false;

      int i;
      for (int j = i = 0; j != arraylist.size(); j = ++i) {
         sprvbh sprvbhx;
         if ((sprvbhx = (sprvbh)arraylist.get(i)).spr_u2595__u2013_/* $VF was: spr▕– */() == sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()) {
            flag = true;
            arraylist.set(i, sprvbh);
         }

         if (sprvbhx.spr_u25D0__u232C_/* $VF was: spr◐⌬ */()) {
            flag1 = true;
         }
      }

      if (!flag) {
         if (sprvbh.spr_u25D0__u232C_/* $VF was: spr◐⌬ */()) {
            if (flag1) {
               throw new IllegalArgumentException(
                  sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "w\u0010z\u001f{\u00054\u0010p\u00154\u00104\u001cu\u0002`\u0014fQ\u007f\u0014mQ`\u001e4\u00104\u0003}\u001fsQ`\u0019u\u00054\u0010x\u0003q\u0010p\b4\u0019u\u00024\u001ez\u0014"
                  )
               );
            }

            arraylist.add(0, sprvbh);
         } else {
            arraylist.add(sprvbh);
         }
      }

      return new sprtbh(arraylist);
   }

      public static com.spire.presentation.packages.sprtbh spr_u00A9__u232B_(com.spire.presentation.packages.sprtbh arg0, com.spire.presentation.packages.sprtbh arg1) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprtbh recoveredValue0 = com.spire.presentation.packages.sprtbh.spr_u25D1__u2326_((com.spire.presentation.packages.sprtbh)(arg0), (com.spire.presentation.packages.sprtbh)(arg1), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
      return (com.spire.presentation.packages.sprtbh)(recoveredValue0);
   }


   @Override
   public sprvbh spr_u2157__u222F_/* $VF was: spr⅗∯ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j != this.spr_u2031_.size(); j = ++i) {
         sprvbh sprvbh = this.spr_u2031_.get(i);
         if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprvbh.spr_u2326__u222C_/* $VF was: spr⌦∬ */())) {
            return sprvbh;
         }
      }

      return null;
   }

   public void spr_u2103__u2046_/* $VF was: spr℃⁆ */(OutputStream outputstream, boolean i) throws IOException {
      int j;
      for (int k = j = 0; k != this.spr_u2031_.size(); k = j) {
         sprvbh sprvbh = this.spr_u2031_.get(j);
         j++;
         sprvbh.spr_u2103__u2046_/* $VF was: spr℃⁆ */(outputstream, (boolean)i);
      }
   }

   public sprtbh(InputStream inputstream, sprrk sprrk) throws IOException {
      this.spr_u2031_ = new ArrayList<>();
      sprmam sprmam;
      int i;
      if ((i = (sprmam = com.spire.presentation.packages.sprmam.spr_uFE3C__u2476_/* $VF was: spr︼⑶ */(inputstream)).spr_u257A__u2476_/* $VF was: spr╺⑶ */()) != 6 && i != 14) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y<k%`*)\"l0);`'nim&l:gn}iz=h;}i~ }!)9|+e jib,pi}(ns)=h.)yq"))
               .append(Integer.toHexString(i))
               .toString()
         );
      }

      sprifm sprifm = spr_u2595__u2326_/* $VF was: spr▕⌦ */(sprmam);
      sprmhm sprmhm = spr_u2541__u232B_/* $VF was: spr╁⌫ */(sprmam);
      List list = spr_u2444__u2326_/* $VF was: spr⑄⌦ */(sprmam);
      ArrayList arraylist = new ArrayList();
      ArrayList arraylist1 = new ArrayList();
      ArrayList arraylist2 = new ArrayList();
      spr_u2532__u2326_/* $VF was: spr┲⌦ */(sprmam, arraylist, arraylist1, arraylist2);

      try {
         this.spr_u2031_.add(new sprvbh(sprifm, sprmhm, list, arraylist, arraylist1, arraylist2, sprrk));

         while (sprmam.spr_u2121__u246B_/* $VF was: spr℡⑫ */() == 14) {
            sprvbh sprvbh;
            if ((sprvbh = spr_u251D__u2326_/* $VF was: spr┝⌦ */(sprmam, sprrk)) != null) {
               this.spr_u2031_.add(sprvbh);
            }
         }
      } catch (sprtqg sprtqg) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0003{\u0012q\u0002g\u0018z\u00164\u0014l\u0012q\u0001`\u0018{\u001f.Q"))
               .append(sprtqg.toString())
               .toString()
         );
      }
   }

   public sprtbh(byte[] abyte, sprrk sprrk) throws IOException {
      this(new ByteArrayInputStream(abyte), sprrk);
   }

   private static java.util.List<com.spire.presentation.packages.sprvbh> spr_u246B__u232B_(java.util.List<com.spire.presentation.packages.sprvbh> arg0) {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((((java.util.List)(arg0)).size())));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((java.util.List)(arg0)).size();
         if (recoveredValue6 == recoveredValue8) {
            return (java.util.List<com.spire.presentation.packages.sprvbh>)((java.util.List)(recoveredValue3));
         } else {
            java.lang.Object recoveredValue9 = ((java.util.List)(arg0)).get((int)(recoveredValue5));
            com.spire.presentation.packages.sprvbh recoveredValue10 = (com.spire.presentation.packages.sprvbh)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprvbh recoveredValue11 = recoveredValue10;
            if (recoveredValue5 != 0) {
               boolean recoveredValue12 = ((com.spire.presentation.packages.sprvbh)(recoveredValue11)).spr_u25D0__u232C_();
               if (!((recoveredValue12 ? 1 : 0) == 0)) {
                  java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprchm.spr_u2156__u201C_((java.lang.String)(("\u007f\u0014mQ$Qw\u0010zQv\u00144\u001ez\u001dmQy\u0010g\u0005q\u00034\u001aq\b"))))));
                  throw recoveredValue16;
               }
               int recoveredValue17 = recoveredValue5 + (1);
               boolean recoveredValue18 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue11));
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue17);
               recoveredValue5 = recoveredValue19;
               recoveredValue6 = recoveredValue20;
               continue looprecoveredValue7;
            } else {
               boolean recoveredValue21 = ((com.spire.presentation.packages.sprvbh)(recoveredValue11)).spr_u25D0__u232C_();
               if (!((recoveredValue21 ? 1 : 0) != 0)) {
                  java.lang.IllegalArgumentException recoveredValue25 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlyy.spr_u2156__u201C_((java.lang.String)(("\"l0)y)$|:}ik,)()$h:},{ib,p"))))));
                  throw recoveredValue25;
               }
               int recoveredValue26 = recoveredValue5 + (1);
               boolean recoveredValue27 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue11));
               int recoveredValue28 = (int)(recoveredValue26);
               int recoveredValue29 = (int)(recoveredValue26);
               recoveredValue5 = recoveredValue28;
               recoveredValue6 = recoveredValue29;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
