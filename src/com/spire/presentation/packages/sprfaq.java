package com.spire.presentation.packages;


import com.spire.presentation.packages.sprccq;
import com.spire.presentation.packages.sprddq;
import com.spire.presentation.packages.spreba;
import com.spire.presentation.packages.sprfcq;
import com.spire.presentation.packages.sprhla;
import com.spire.presentation.packages.sprihq;
import com.spire.presentation.packages.sprjth;
import com.spire.presentation.packages.sprjzp;
import com.spire.presentation.packages.sprlsp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprtpp;
import com.spire.presentation.packages.sprtzp;
import com.spire.presentation.packages.sprvwp;
import com.spire.presentation.packages.sprwda;
import com.spire.presentation.packages.sprwdq;
import com.spire.presentation.packages.sprxvh;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

public final class sprfaq implements Closeable {
   private long spr_u224C_;
   public static final String spr_u232D_ = "journal";
   private final int spr_u222E_;
   private boolean spr_u232C_;
   private final spreba spr_u224B_;
   private static final sprwda spr_uFE34_;
   private static final String spr_u2042_ = "DIRTY";
   private sprhla spr_uFE3C_;
   private boolean spr_u2023_;
   public static final String spr_u2013_ = "1";
   public static final String spr_uFEFF__u2014_ = "libcore.io.DiskLruCache";
   private final LinkedHashMap<String, sprjzp> spr_u00AC_;
   public static final String spr_uFE3B_ = "journal.tmp";
   private final File spr_u203B_;
   private static final String spr_u00A7_ = "CLEAN";
   public static final String spr_u2046_ = "journal.bkp";
   private long spr_u2122_ = 0L;
   private int spr_u2021_;
   private boolean spr_u2022_;
   private static final String spr_u00AE_ = "READ";
   private long spr_u00A9_;
   private static final String spr_u2019_ = "REMOVE";
   private final int spr_u00B6_;
   private final File spr_u201C_;
   private final File spr_u2018_;
   private final Executor spr_u2020_;
   public static final long spr_u2026_ = -1L;
   public static final Pattern spr_u203C_;
   private final Runnable spr_u201D_;
   private final File spr_u2031_;

   public static final boolean spr_u2030_;
   static {
      spr_u2030_ = !sprfaq.class.desiredAssertionStatus();
      spr_u203C_ = Pattern.compile(sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hq>j#=*O>Mh!?!! n"));
      spr_uFE34_ = new sprddq();
   }


   public static int spr_u2444__u2534_(sprfaq cache) {
      return cache.spr_u222E_;
   }

   public static File spr_u2531__u2535_(sprfaq cache) {
      return cache.spr_u203B_;
   }

   public static spreba spr_u25D0__u2535_(sprfaq cache) {
      return cache.spr_u224B_;
   }

   public synchronized boolean spr_u21C6__u2509_/* $VF was: spr⇆┉ */() {
      return this.spr_u2023_;
   }

   public com.spire.presentation.packages.sprwdq spr_u2550__u2535_(java.lang.String arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprwdq recoveredValue0 = this.spr_u258F__u2535_((java.lang.String)(arg0), (long)(-1L));
      return (com.spire.presentation.packages.sprwdq)(recoveredValue0);
   }

   public void spr_u252D__u250E_/* $VF was: spr┭┎ */() throws IOException {
      this.close();
      this.spr_u224B_.spr_u250E__u00AE_/* $VF was: spr┎® */(this.spr_u203B_);
   }

   public synchronized boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) throws IOException {
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2555__u2535_/* $VF was: spr╕┵ */();
      this.spr_u2526__u2534_/* $VF was: spr┦┴ */(s);
      sprjzp sprjzp;
      return (sprjzp = this.spr_u00AC_.get(s)) == null ? false : this.spr_u2109__u2535_/* $VF was: spr℉┵ */(sprjzp);
   }

   public synchronized Iterator<sprfcq> spr_u00B6__u2534_/* $VF was: spr¶┴ */() throws IOException {
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return new sprtzp(this);
   }

   public synchronized sprfcq spr_u251A_/* $VF was: spr┚ */(String s) throws IOException {
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2555__u2535_/* $VF was: spr╕┵ */();
      this.spr_u2526__u2534_/* $VF was: spr┦┴ */(s);
      sprjzp sprjzp;
      if ((sprjzp = this.spr_u00AC_.get(s)) != null && sprjzp.spr_u215F__u2535_/* $VF was: spr⅟┵ */(sprjzp)) {
         sprfcq sprfcq;
         if ((sprfcq = sprjzp.spr_u2541__u2536_/* $VF was: spr╁┶ */()) == null) {
            return null;
         }

         this.spr_u2021_++;
         this.spr_uFE3C_.spr_u250D__u00AE_/* $VF was: spr┍® */("READ").spr_u2592__u00A9_/* $VF was: spr▒© */(32).spr_u250D__u00AE_/* $VF was: spr┍® */(s).spr_u2592__u00A9_/* $VF was: spr▒© */(10);
         if (this.spr_u244A__u2534_/* $VF was: spr⑊┴ */()) {
            this.spr_u2020_.execute(this.spr_u201D_);
         }

         return sprfcq;
      } else {
         return null;
      }
   }

   public synchronized void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      if (this.spr_u232C_) {
         this.spr_u2555__u2535_/* $VF was: spr╕┵ */();
         this.spr_u00A7__u250D_/* $VF was: spr§┍ */();
         this.spr_uFE3C_.flush();
      }
   }

   public synchronized long spr_u2505__u2534_/* $VF was: spr┅┴ */() {
      return this.spr_u224C_;
   }

   public synchronized void spr_u250A__u2018_() throws java.io.IOException {
      boolean recoveredValue0 = com.spire.presentation.packages.sprfaq.spr_u2030_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_;
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            return;
         }
         com.spire.presentation.packages.spreba recoveredValue2 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
         java.io.File recoveredValue3 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
         boolean recoveredValue4 = ((com.spire.presentation.packages.spreba)(recoveredValue2)).spr_u253C__u00AE_((java.io.File)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spreba recoveredValue5 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
            java.io.File recoveredValue6 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
            boolean recoveredValue7 = ((com.spire.presentation.packages.spreba)(recoveredValue5)).spr_u253C__u00AE_((java.io.File)(recoveredValue6));
            if (!((recoveredValue7 ? 1 : 0) == 0)) {
               try {
                  this.spr_u2528__u2535_();
                  this.spr_u2530__u2535_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                  return;
               } catch (java.io.IOException recoveredValue8) {
                  com.spire.presentation.packages.sprlsp recoveredValue9 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                  java.lang.StringBuilder recoveredValue11 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue12 = "ib^`ayXHLhEn\r";
                  java.lang.String recoveredValue13 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
                  java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue11)).insert((int)(0), (java.lang.String)(recoveredValue13));
                  java.io.File recoveredValue15 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue14)).append((java.lang.Object)(recoveredValue15));
                  java.lang.String recoveredValue17 = "3y`0p\u007fabf`g*3";
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                  java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue18));
                  java.lang.String recoveredValue20 = ((java.io.IOException)(recoveredValue8)).getMessage();
                  java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue19)).append((java.lang.String)(recoveredValue20));
                  java.lang.String recoveredValue22 = "'\ryHfB}DeJ";
                  java.lang.String recoveredValue23 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
                  java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue21)).append((java.lang.String)(recoveredValue23));
                  java.lang.String recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue24)).toString();
                  ((com.spire.presentation.packages.sprlsp)(recoveredValue9)).spr_u2247__u2534_((java.lang.String)(recoveredValue25));
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                  this.spr_u2121__u2535_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                  return;
               }
            }
            this.spr_u2121__u2535_();
            ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
            return;
         } else {
            com.spire.presentation.packages.spreba recoveredValue26 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
            java.io.File recoveredValue27 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
            boolean recoveredValue28 = ((com.spire.presentation.packages.spreba)(recoveredValue26)).spr_u253C__u00AE_((java.io.File)(recoveredValue27));
            if ((recoveredValue28 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spreba recoveredValue29 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue30 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
               java.io.File recoveredValue31 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               ((com.spire.presentation.packages.spreba)(recoveredValue29)).spr_u2594__u00A9_((java.io.File)(recoveredValue30), (java.io.File)(recoveredValue31));
               com.spire.presentation.packages.spreba recoveredValue32 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue33 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               boolean recoveredValue34 = ((com.spire.presentation.packages.spreba)(recoveredValue32)).spr_u253C__u00AE_((java.io.File)(recoveredValue33));
               if (!((recoveredValue34 ? 1 : 0) == 0)) {
                  try {
                     this.spr_u2528__u2535_();
                     this.spr_u2530__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  } catch (java.io.IOException recoveredValue35) {
                     com.spire.presentation.packages.sprlsp recoveredValue36 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                     java.lang.StringBuilder recoveredValue38 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue39 = "ib^`ayXHLhEn\r";
                     java.lang.String recoveredValue40 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
                     java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue38)).insert((int)(0), (java.lang.String)(recoveredValue40));
                     java.io.File recoveredValue42 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                     java.lang.StringBuilder recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue41)).append((java.lang.Object)(recoveredValue42));
                     java.lang.String recoveredValue44 = "3y`0p\u007fabf`g*3";
                     java.lang.String recoveredValue45 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
                     java.lang.StringBuilder recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue43)).append((java.lang.String)(recoveredValue45));
                     java.lang.String recoveredValue47 = ((java.io.IOException)(recoveredValue35)).getMessage();
                     java.lang.StringBuilder recoveredValue48 = ((java.lang.StringBuilder)(recoveredValue46)).append((java.lang.String)(recoveredValue47));
                     java.lang.String recoveredValue49 = "'\ryHfB}DeJ";
                     java.lang.String recoveredValue50 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                     java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue48)).append((java.lang.String)(recoveredValue50));
                     java.lang.String recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue51)).toString();
                     ((com.spire.presentation.packages.sprlsp)(recoveredValue36)).spr_u2247__u2534_((java.lang.String)(recoveredValue52));
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                     this.spr_u2121__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               this.spr_u2121__u2535_();
               ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
               return;
            } else {
               com.spire.presentation.packages.spreba recoveredValue53 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue54 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreba)(recoveredValue53)).spr_u2018__u00AE_((java.io.File)(recoveredValue54));
               com.spire.presentation.packages.spreba recoveredValue55 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue56 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               boolean recoveredValue57 = ((com.spire.presentation.packages.spreba)(recoveredValue55)).spr_u253C__u00AE_((java.io.File)(recoveredValue56));
               if (!((recoveredValue57 ? 1 : 0) == 0)) {
                  try {
                     this.spr_u2528__u2535_();
                     this.spr_u2530__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  } catch (java.io.IOException recoveredValue58) {
                     com.spire.presentation.packages.sprlsp recoveredValue59 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                     java.lang.StringBuilder recoveredValue61 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue62 = "ib^`ayXHLhEn\r";
                     java.lang.String recoveredValue63 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                     java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue61)).insert((int)(0), (java.lang.String)(recoveredValue63));
                     java.io.File recoveredValue65 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                     java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue64)).append((java.lang.Object)(recoveredValue65));
                     java.lang.String recoveredValue67 = "3y`0p\u007fabf`g*3";
                     java.lang.String recoveredValue68 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
                     java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue66)).append((java.lang.String)(recoveredValue68));
                     java.lang.String recoveredValue70 = ((java.io.IOException)(recoveredValue58)).getMessage();
                     java.lang.StringBuilder recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue69)).append((java.lang.String)(recoveredValue70));
                     java.lang.String recoveredValue72 = "'\ryHfB}DeJ";
                     java.lang.String recoveredValue73 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                     java.lang.StringBuilder recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue71)).append((java.lang.String)(recoveredValue73));
                     java.lang.String recoveredValue75 = ((java.lang.StringBuilder)(recoveredValue74)).toString();
                     ((com.spire.presentation.packages.sprlsp)(recoveredValue59)).spr_u2247__u2534_((java.lang.String)(recoveredValue75));
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                     this.spr_u2121__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               this.spr_u2121__u2535_();
               ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
               return;
            }
         }
      } else {
         boolean recoveredValue76 = java.lang.Thread.holdsLock((java.lang.Object)(this));
         if (!((recoveredValue76 ? 1 : 0) != 0)) {
            java.lang.AssertionError recoveredValue78 = new java.lang.AssertionError();
            throw recoveredValue78;
         }
         boolean recoveredValue79 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_;
         if (!((recoveredValue79 ? 1 : 0) == 0)) {
            return;
         }
         com.spire.presentation.packages.spreba recoveredValue80 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
         java.io.File recoveredValue81 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
         boolean recoveredValue82 = ((com.spire.presentation.packages.spreba)(recoveredValue80)).spr_u253C__u00AE_((java.io.File)(recoveredValue81));
         if ((recoveredValue82 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spreba recoveredValue83 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
            java.io.File recoveredValue84 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
            boolean recoveredValue85 = ((com.spire.presentation.packages.spreba)(recoveredValue83)).spr_u253C__u00AE_((java.io.File)(recoveredValue84));
            if (!((recoveredValue85 ? 1 : 0) == 0)) {
               try {
                  this.spr_u2528__u2535_();
                  this.spr_u2530__u2535_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                  return;
               } catch (java.io.IOException recoveredValue86) {
                  com.spire.presentation.packages.sprlsp recoveredValue87 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                  java.lang.StringBuilder recoveredValue89 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue90 = "ib^`ayXHLhEn\r";
                  java.lang.String recoveredValue91 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue90));
                  java.lang.StringBuilder recoveredValue92 = ((java.lang.StringBuilder)(recoveredValue89)).insert((int)(0), (java.lang.String)(recoveredValue91));
                  java.io.File recoveredValue93 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                  java.lang.StringBuilder recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue92)).append((java.lang.Object)(recoveredValue93));
                  java.lang.String recoveredValue95 = "3y`0p\u007fabf`g*3";
                  java.lang.String recoveredValue96 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
                  java.lang.StringBuilder recoveredValue97 = ((java.lang.StringBuilder)(recoveredValue94)).append((java.lang.String)(recoveredValue96));
                  java.lang.String recoveredValue98 = ((java.io.IOException)(recoveredValue86)).getMessage();
                  java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue97)).append((java.lang.String)(recoveredValue98));
                  java.lang.String recoveredValue100 = "'\ryHfB}DeJ";
                  java.lang.String recoveredValue101 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue100));
                  java.lang.StringBuilder recoveredValue102 = ((java.lang.StringBuilder)(recoveredValue99)).append((java.lang.String)(recoveredValue101));
                  java.lang.String recoveredValue103 = ((java.lang.StringBuilder)(recoveredValue102)).toString();
                  ((com.spire.presentation.packages.sprlsp)(recoveredValue87)).spr_u2247__u2534_((java.lang.String)(recoveredValue103));
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                  this.spr_u2121__u2535_();
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                  return;
               }
            }
            this.spr_u2121__u2535_();
            ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
            return;
         } else {
            com.spire.presentation.packages.spreba recoveredValue104 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
            java.io.File recoveredValue105 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
            boolean recoveredValue106 = ((com.spire.presentation.packages.spreba)(recoveredValue104)).spr_u253C__u00AE_((java.io.File)(recoveredValue105));
            if ((recoveredValue106 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spreba recoveredValue107 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue108 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
               java.io.File recoveredValue109 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               ((com.spire.presentation.packages.spreba)(recoveredValue107)).spr_u2594__u00A9_((java.io.File)(recoveredValue108), (java.io.File)(recoveredValue109));
               com.spire.presentation.packages.spreba recoveredValue110 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue111 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               boolean recoveredValue112 = ((com.spire.presentation.packages.spreba)(recoveredValue110)).spr_u253C__u00AE_((java.io.File)(recoveredValue111));
               if (!((recoveredValue112 ? 1 : 0) == 0)) {
                  try {
                     this.spr_u2528__u2535_();
                     this.spr_u2530__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  } catch (java.io.IOException recoveredValue113) {
                     com.spire.presentation.packages.sprlsp recoveredValue114 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                     java.lang.StringBuilder recoveredValue116 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue117 = "ib^`ayXHLhEn\r";
                     java.lang.String recoveredValue118 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue117));
                     java.lang.StringBuilder recoveredValue119 = ((java.lang.StringBuilder)(recoveredValue116)).insert((int)(0), (java.lang.String)(recoveredValue118));
                     java.io.File recoveredValue120 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                     java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue119)).append((java.lang.Object)(recoveredValue120));
                     java.lang.String recoveredValue122 = "3y`0p\u007fabf`g*3";
                     java.lang.String recoveredValue123 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue122));
                     java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue121)).append((java.lang.String)(recoveredValue123));
                     java.lang.String recoveredValue125 = ((java.io.IOException)(recoveredValue113)).getMessage();
                     java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue124)).append((java.lang.String)(recoveredValue125));
                     java.lang.String recoveredValue127 = "'\ryHfB}DeJ";
                     java.lang.String recoveredValue128 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue127));
                     java.lang.StringBuilder recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue126)).append((java.lang.String)(recoveredValue128));
                     java.lang.String recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue129)).toString();
                     ((com.spire.presentation.packages.sprlsp)(recoveredValue114)).spr_u2247__u2534_((java.lang.String)(recoveredValue130));
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                     this.spr_u2121__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               this.spr_u2121__u2535_();
               ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
               return;
            } else {
               com.spire.presentation.packages.spreba recoveredValue131 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue132 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
               ((com.spire.presentation.packages.spreba)(recoveredValue131)).spr_u2018__u00AE_((java.io.File)(recoveredValue132));
               com.spire.presentation.packages.spreba recoveredValue133 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
               java.io.File recoveredValue134 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
               boolean recoveredValue135 = ((com.spire.presentation.packages.spreba)(recoveredValue133)).spr_u253C__u00AE_((java.io.File)(recoveredValue134));
               if (!((recoveredValue135 ? 1 : 0) == 0)) {
                  try {
                     this.spr_u2528__u2535_();
                     this.spr_u2530__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  } catch (java.io.IOException recoveredValue136) {
                     com.spire.presentation.packages.sprlsp recoveredValue137 = com.spire.presentation.packages.sprlsp.spr_u2500_();
                     java.lang.StringBuilder recoveredValue139 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue140 = "ib^`ayXHLhEn\r";
                     java.lang.String recoveredValue141 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue140));
                     java.lang.StringBuilder recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue139)).insert((int)(0), (java.lang.String)(recoveredValue141));
                     java.io.File recoveredValue143 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u203B_;
                     java.lang.StringBuilder recoveredValue144 = ((java.lang.StringBuilder)(recoveredValue142)).append((java.lang.Object)(recoveredValue143));
                     java.lang.String recoveredValue145 = "3y`0p\u007fabf`g*3";
                     java.lang.String recoveredValue146 = com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(recoveredValue145));
                     java.lang.StringBuilder recoveredValue147 = ((java.lang.StringBuilder)(recoveredValue144)).append((java.lang.String)(recoveredValue146));
                     java.lang.String recoveredValue148 = ((java.io.IOException)(recoveredValue136)).getMessage();
                     java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue147)).append((java.lang.String)(recoveredValue148));
                     java.lang.String recoveredValue150 = "'\ryHfB}DeJ";
                     java.lang.String recoveredValue151 = com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(recoveredValue150));
                     java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue149)).append((java.lang.String)(recoveredValue151));
                     java.lang.String recoveredValue153 = ((java.lang.StringBuilder)(recoveredValue152)).toString();
                     ((com.spire.presentation.packages.sprlsp)(recoveredValue137)).spr_u2247__u2534_((java.lang.String)(recoveredValue153));
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u252D__u250E_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2023_ = ((0 & 1) != 0);
                     this.spr_u2121__u2535_();
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
                     return;
                  }
               }
               this.spr_u2121__u2535_();
               ((com.spire.presentation.packages.sprfaq)(this)).spr_u232C_ = ((1 & 1) != 0);
               return;
            }
         }
      }
   }

   public File spr_u251C__u2535_/* $VF was: spr├┵ */() {
      return this.spr_u203B_;
   }

   public synchronized void spr_u2502__u2534_/* $VF was: spr│┴ */(long i) {
      this.spr_u224C_ = i;
      if (this.spr_u232C_) {
         this.spr_u2020_.execute(this.spr_u201D_);
      }
   }

   public synchronized long spr_u2339_/* $VF was: spr⌹ */() throws IOException {
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u2122_;
   }

   public static sprfaq spr_u2536__u2535_/* $VF was: spr┶┵ */(spreba spreba, File file1, int i, int j, long k) {
      if (k <= 0L) {
         throw new IllegalArgumentException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("fLs~bWn\r7\u0010+\u001d"));
      }

      if (j <= 0) {
         throw new IllegalArgumentException(sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("eq\u007fevS|e}d3,.0#"));
      }

      ThreadPoolExecutor threadpoolexecutor = new ThreadPoolExecutor(
         0,
         1,
         60L,
         TimeUnit.SECONDS,
         new LinkedBlockingQueue<>(),
         sprtpp.spr_u2501__u2534_/* $VF was: spr━┴ */(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("b`e\u007fY{\rODxFG_~njNcH"), true)
      );
      return new sprfaq(spreba, file1, i, j, k, threadpoolexecutor);
   }

   public sprfaq(spreba spreba, File file1, int i, int j, long k, Executor executor) {
      this.spr_u00AC_ = new LinkedHashMap<>(0, 0.75F, true);
      this.spr_u00A9_ = 0L;
      this.spr_u201D_ = new sprccq(this);
      this.spr_u224B_ = spreba;
      this.spr_u203B_ = file1;
      this.spr_u00B6_ = i;
      this.spr_u2018_ = new File(file1, "journal");
      this.spr_u2031_ = new File(file1, "journal.tmp");
      this.spr_u201C_ = new File(file1, "journal.bkp");
      this.spr_u222E_ = j;
      this.spr_u224C_ = k;
      this.spr_u2020_ = executor;
   }

   public synchronized void spr_u2019__u2534_/* $VF was: spr’┴ */() throws IOException {
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      Collection collection = this.spr_u00AC_.values();
      sprjzp[] asprjzp1 = new sprjzp[this.spr_u00AC_.size()];
      boolean flag = true;
      sprjzp[] asprjzp;
      int i = (asprjzp = (com.spire.presentation.packages.sprjzp[])collection.toArray(asprjzp1)).length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprjzp sprjzp = asprjzp[j];
         j++;
         this.spr_u2109__u2535_/* $VF was: spr℉┵ */(sprjzp);
      }
   }

   @Override
   public synchronized void close() throws IOException {
      if (this.spr_u232C_ && !this.spr_u2023_) {
         Collection collection = this.spr_u00AC_.values();
         sprjzp[] asprjzp1 = new sprjzp[this.spr_u00AC_.size()];
         boolean flag = true;
         sprjzp[] asprjzp;
         int i = (asprjzp = (sprjzp[])collection.toArray(asprjzp1)).length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            sprjzp sprjzp;
            if (com.spire.presentation.packages.sprjzp.spr_u2516__u2535_/* $VF was: spr┖┵ */(sprjzp = asprjzp[j]) != null) {
               sprjzp.spr_u2516__u2535_/* $VF was: spr┖┵ */(sprjzp).spr_u2109__u00AE_/* $VF was: spr℉® */();
            }
         }

         this.spr_u00A7__u250D_/* $VF was: spr§┍ */();
         this.spr_uFE3C_.close();
         this.spr_uFE3C_ = null;
         this.spr_u2023_ = true;
      } else {
         this.spr_u2023_ = true;
      }
   }

   private synchronized void spr_u2555__u2535_() {
      if (this.spr_u21C6__u2509_()) {
         throw new IllegalStateException(sprxvh.spr_u2156__u201C_("pqpxv0zc3s\u007f\u007f`uw"));
      }
   }

   private void spr_u2526__u2534_(String arg0) {
      if (!spr_u203C_.matcher(arg0).matches()) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprjth.spr_u2156__u201C_("`Hr^+@~^\u007f\rfL\u007fNc\ryHlHs\rPL&W;\u00002r&pp\u001c'\u001c9\u001dv\u0017+\u000f")).append(arg0).append(sprxvh.spr_u2156__u201C_("1")).toString());
      }
   }

   private boolean spr_u2109__u2535_(sprjzp arg0) throws IOException {
      if (sprjzp.spr_u2516__u2535_(arg0) != null) {
         sprwdq.spr_u252C__u2535_(sprjzp.spr_u2516__u2535_(arg0), true);
      }

      int var2;
      for(int var10000 = var2 = 0; var10000 < this.spr_u222E_; var10000 = var2) {
         this.spr_u224B_.spr_u2018__u00AE_(sprjzp.spr_u322B__u20E1__u2535_(arg0)[var2]);
         this.spr_u2122_ -= sprjzp.spr_u257E__u2535_(arg0)[var2];
         sprjzp.spr_u257E__u2535_(arg0)[var2++] = 0L;
      }

      ++this.spr_u2021_;
      this.spr_uFE3C_.spr_u250D__u00AE_("REMOVE").spr_u2592__u00A9_(32).spr_u250D__u00AE_(sprjzp.spr_u2103__u2535_(arg0)).spr_u2592__u00A9_(10);
      this.spr_u00AC_.remove(sprjzp.spr_u2103__u2535_(arg0));
      if (this.spr_u244A__u2534_()) {
         this.spr_u2020_.execute(this.spr_u201D_);
      }

      return true;
   }

   private void spr_u00A7__u250D_() throws IOException {
      sprfaq var10000 = this;

      while(var10000.spr_u2122_ > this.spr_u224C_) {
         sprjzp var1 = (sprjzp)this.spr_u00AC_.values().iterator().next();
         var10000 = this;
         this.spr_u2109__u2535_(var1);
      }

   }

   private /* synthetic */ boolean spr_u244A__u2534_() {
        if (this.spr_u2021_ >= 2000) {
            sprfaq sprfaq2 = this;
            if (sprfaq2.spr_u2021_ >= sprfaq2.spr_u00AC_.size()) {
                return true;
            }
        }
        return false;
    }

   public static /* synthetic */ boolean spr_u224B__u2535_(sprfaq arg0) {
        return arg0.spr_u2023_;
    }

   public static com.spire.presentation.packages.sprwdq spr_u233A__u2534_(com.spire.presentation.packages.sprfaq arg0, java.lang.String arg1, long arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprwdq recoveredValue0 = arg0.spr_u258F__u2535_((java.lang.String)(arg1), (long)(arg2));
      return (com.spire.presentation.packages.sprwdq)(recoveredValue0);
   }

   private synchronized com.spire.presentation.packages.sprwdq spr_u258F__u2535_(java.lang.String arg0, long arg1) throws java.io.IOException {
      ((com.spire.presentation.packages.sprfaq)(this)).spr_u250A__u2018_();
      this.spr_u2555__u2535_();
      this.spr_u2526__u2534_((java.lang.String)(arg0));
      java.util.LinkedHashMap recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
      java.lang.Object recoveredValue1 = ((java.util.LinkedHashMap)(recoveredValue0)).get((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprjzp recoveredValue2 = (com.spire.presentation.packages.sprjzp)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprjzp recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 > -1L ? 1 : arg1 == -1L ? 0 : -1);
      if (recoveredValue4 == 0) {
         if (recoveredValue3 == null) {
            com.spire.presentation.packages.sprhla recoveredValue5 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
            java.lang.String recoveredValue6 = "DIRTY";
            com.spire.presentation.packages.sprhla recoveredValue7 = ((com.spire.presentation.packages.sprhla)(recoveredValue5)).spr_u250D__u00AE_((java.lang.String)(recoveredValue6));
            com.spire.presentation.packages.sprhla recoveredValue8 = ((com.spire.presentation.packages.sprhla)(recoveredValue7)).spr_u2592__u00A9_((int)(32));
            com.spire.presentation.packages.sprhla recoveredValue9 = ((com.spire.presentation.packages.sprhla)(recoveredValue8)).spr_u250D__u00AE_((java.lang.String)(arg0));
            com.spire.presentation.packages.sprhla recoveredValue10 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2592__u00A9_((int)(10));
            com.spire.presentation.packages.sprhla recoveredValue11 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
            ((com.spire.presentation.packages.sprhla)(recoveredValue11)).flush();
            boolean recoveredValue12 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2022_;
            if (!((recoveredValue12 ? 1 : 0) == 0)) {
               return (com.spire.presentation.packages.sprwdq)(null);
            }
            if (recoveredValue3 != null) {
               com.spire.presentation.packages.sprwdq recoveredValue14 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprwdq recoveredValue15 = recoveredValue14;
               com.spire.presentation.packages.sprwdq recoveredValue16 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprwdq)(recoveredValue15));
               return (com.spire.presentation.packages.sprwdq)(recoveredValue15);
            } else {
               com.spire.presentation.packages.sprjzp recoveredValue18 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(arg0), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprjzp recoveredValue19 = recoveredValue18;
               java.util.LinkedHashMap recoveredValue20 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
               java.lang.Object recoveredValue21 = ((java.util.LinkedHashMap)(recoveredValue20)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue19));
               com.spire.presentation.packages.sprwdq recoveredValue23 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue19), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprwdq recoveredValue24 = recoveredValue23;
               com.spire.presentation.packages.sprwdq recoveredValue25 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue19), (com.spire.presentation.packages.sprwdq)(recoveredValue24));
               return (com.spire.presentation.packages.sprwdq)(recoveredValue24);
            }
         } else {
            com.spire.presentation.packages.sprwdq recoveredValue26 = com.spire.presentation.packages.sprjzp.spr_u2516__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3));
            if (!(recoveredValue26 == null)) {
               return (com.spire.presentation.packages.sprwdq)(null);
            }
            com.spire.presentation.packages.sprhla recoveredValue27 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
            java.lang.String recoveredValue28 = "DIRTY";
            com.spire.presentation.packages.sprhla recoveredValue29 = ((com.spire.presentation.packages.sprhla)(recoveredValue27)).spr_u250D__u00AE_((java.lang.String)(recoveredValue28));
            com.spire.presentation.packages.sprhla recoveredValue30 = ((com.spire.presentation.packages.sprhla)(recoveredValue29)).spr_u2592__u00A9_((int)(32));
            com.spire.presentation.packages.sprhla recoveredValue31 = ((com.spire.presentation.packages.sprhla)(recoveredValue30)).spr_u250D__u00AE_((java.lang.String)(arg0));
            com.spire.presentation.packages.sprhla recoveredValue32 = ((com.spire.presentation.packages.sprhla)(recoveredValue31)).spr_u2592__u00A9_((int)(10));
            com.spire.presentation.packages.sprhla recoveredValue33 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
            ((com.spire.presentation.packages.sprhla)(recoveredValue33)).flush();
            boolean recoveredValue34 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2022_;
            if (!((recoveredValue34 ? 1 : 0) == 0)) {
               return (com.spire.presentation.packages.sprwdq)(null);
            }
            if (recoveredValue3 != null) {
               com.spire.presentation.packages.sprwdq recoveredValue36 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprwdq recoveredValue37 = recoveredValue36;
               com.spire.presentation.packages.sprwdq recoveredValue38 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprwdq)(recoveredValue37));
               return (com.spire.presentation.packages.sprwdq)(recoveredValue37);
            } else {
               com.spire.presentation.packages.sprjzp recoveredValue40 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(arg0), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprjzp recoveredValue41 = recoveredValue40;
               java.util.LinkedHashMap recoveredValue42 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
               java.lang.Object recoveredValue43 = ((java.util.LinkedHashMap)(recoveredValue42)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue41));
               com.spire.presentation.packages.sprwdq recoveredValue45 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue41), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprwdq recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.sprwdq recoveredValue47 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue41), (com.spire.presentation.packages.sprwdq)(recoveredValue46));
               return (com.spire.presentation.packages.sprwdq)(recoveredValue46);
            }
         }
      } else {
         if (recoveredValue3 == null) {
            return (com.spire.presentation.packages.sprwdq)(null);
         } else {
            long recoveredValue48 = com.spire.presentation.packages.sprjzp.spr_u2579__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3));
            int recoveredValue49 = (recoveredValue48 > arg1 ? 1 : recoveredValue48 == arg1 ? 0 : -1);
            if (!(recoveredValue49 == 0)) {
               return (com.spire.presentation.packages.sprwdq)(null);
            }
            if (recoveredValue3 == null) {
               com.spire.presentation.packages.sprhla recoveredValue50 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
               java.lang.String recoveredValue51 = "DIRTY";
               com.spire.presentation.packages.sprhla recoveredValue52 = ((com.spire.presentation.packages.sprhla)(recoveredValue50)).spr_u250D__u00AE_((java.lang.String)(recoveredValue51));
               com.spire.presentation.packages.sprhla recoveredValue53 = ((com.spire.presentation.packages.sprhla)(recoveredValue52)).spr_u2592__u00A9_((int)(32));
               com.spire.presentation.packages.sprhla recoveredValue54 = ((com.spire.presentation.packages.sprhla)(recoveredValue53)).spr_u250D__u00AE_((java.lang.String)(arg0));
               com.spire.presentation.packages.sprhla recoveredValue55 = ((com.spire.presentation.packages.sprhla)(recoveredValue54)).spr_u2592__u00A9_((int)(10));
               com.spire.presentation.packages.sprhla recoveredValue56 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
               ((com.spire.presentation.packages.sprhla)(recoveredValue56)).flush();
               boolean recoveredValue57 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2022_;
               if (!((recoveredValue57 ? 1 : 0) == 0)) {
                  return (com.spire.presentation.packages.sprwdq)(null);
               }
               if (recoveredValue3 != null) {
                  com.spire.presentation.packages.sprwdq recoveredValue59 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprwdq recoveredValue60 = recoveredValue59;
                  com.spire.presentation.packages.sprwdq recoveredValue61 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprwdq)(recoveredValue60));
                  return (com.spire.presentation.packages.sprwdq)(recoveredValue60);
               } else {
                  com.spire.presentation.packages.sprjzp recoveredValue63 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(arg0), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprjzp recoveredValue64 = recoveredValue63;
                  java.util.LinkedHashMap recoveredValue65 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                  java.lang.Object recoveredValue66 = ((java.util.LinkedHashMap)(recoveredValue65)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue64));
                  com.spire.presentation.packages.sprwdq recoveredValue68 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue64), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprwdq recoveredValue69 = recoveredValue68;
                  com.spire.presentation.packages.sprwdq recoveredValue70 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue64), (com.spire.presentation.packages.sprwdq)(recoveredValue69));
                  return (com.spire.presentation.packages.sprwdq)(recoveredValue69);
               }
            } else {
               com.spire.presentation.packages.sprwdq recoveredValue71 = com.spire.presentation.packages.sprjzp.spr_u2516__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3));
               if (!(recoveredValue71 == null)) {
                  return (com.spire.presentation.packages.sprwdq)(null);
               }
               com.spire.presentation.packages.sprhla recoveredValue72 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
               java.lang.String recoveredValue73 = "DIRTY";
               com.spire.presentation.packages.sprhla recoveredValue74 = ((com.spire.presentation.packages.sprhla)(recoveredValue72)).spr_u250D__u00AE_((java.lang.String)(recoveredValue73));
               com.spire.presentation.packages.sprhla recoveredValue75 = ((com.spire.presentation.packages.sprhla)(recoveredValue74)).spr_u2592__u00A9_((int)(32));
               com.spire.presentation.packages.sprhla recoveredValue76 = ((com.spire.presentation.packages.sprhla)(recoveredValue75)).spr_u250D__u00AE_((java.lang.String)(arg0));
               com.spire.presentation.packages.sprhla recoveredValue77 = ((com.spire.presentation.packages.sprhla)(recoveredValue76)).spr_u2592__u00A9_((int)(10));
               com.spire.presentation.packages.sprhla recoveredValue78 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
               ((com.spire.presentation.packages.sprhla)(recoveredValue78)).flush();
               boolean recoveredValue79 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2022_;
               if (!((recoveredValue79 ? 1 : 0) == 0)) {
                  return (com.spire.presentation.packages.sprwdq)(null);
               }
               if (recoveredValue3 != null) {
                  com.spire.presentation.packages.sprwdq recoveredValue81 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprwdq recoveredValue82 = recoveredValue81;
                  com.spire.presentation.packages.sprwdq recoveredValue83 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue3), (com.spire.presentation.packages.sprwdq)(recoveredValue82));
                  return (com.spire.presentation.packages.sprwdq)(recoveredValue82);
               } else {
                  com.spire.presentation.packages.sprjzp recoveredValue85 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(arg0), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprjzp recoveredValue86 = recoveredValue85;
                  java.util.LinkedHashMap recoveredValue87 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                  java.lang.Object recoveredValue88 = ((java.util.LinkedHashMap)(recoveredValue87)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue86));
                  com.spire.presentation.packages.sprwdq recoveredValue90 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue86), (com.spire.presentation.packages.sprccq)(null));
                  com.spire.presentation.packages.sprwdq recoveredValue91 = recoveredValue90;
                  com.spire.presentation.packages.sprwdq recoveredValue92 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue86), (com.spire.presentation.packages.sprwdq)(recoveredValue91));
                  return (com.spire.presentation.packages.sprwdq)(recoveredValue91);
               }
            }
         }
      }
   }

   public static java.util.LinkedHashMap spr_u2510__u2534_(com.spire.presentation.packages.sprfaq arg0) {
      java.util.LinkedHashMap recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(arg0)).spr_u00AC_;
      return (java.util.LinkedHashMap)(recoveredValue0);
   }

   public static boolean spr_u253D__u2535_(com.spire.presentation.packages.sprfaq arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(arg0)).spr_u232C_;
      return recoveredValue0;
   }

   public static void spr_uFEFF__u2014__u2534_(com.spire.presentation.packages.sprfaq arg0) throws java.io.IOException {
      arg0.spr_u00A7__u250D_();
      return;
   }

   public static boolean spr_u257A__u2535_(com.spire.presentation.packages.sprfaq arg0) {
      boolean recoveredValue0 = arg0.spr_u244A__u2534_();
      return recoveredValue0;
   }

   public static void spr_u2540__u2535_(com.spire.presentation.packages.sprfaq arg0, com.spire.presentation.packages.sprwdq arg1, boolean arg2) throws java.io.IOException {
      arg0.spr_u2545__u2535_((com.spire.presentation.packages.sprwdq)(arg1), (boolean)(arg2));
      return;
   }

   public static int spr_u258D__u2535_(com.spire.presentation.packages.sprfaq arg0, int arg1) {
      ((com.spire.presentation.packages.sprfaq)(arg0)).spr_u2021_ = arg1;
      return (int)(arg1);
   }

   public static boolean spr_u2543__u2535_(com.spire.presentation.packages.sprfaq arg0, boolean arg1) {
      ((com.spire.presentation.packages.sprfaq)(arg0)).spr_u2022_ = arg1;
      return arg1;
   }

   public static void spr_u203C__u2534_(com.spire.presentation.packages.sprfaq arg0) throws java.io.IOException {
      arg0.spr_u2121__u2535_();
      return;
   }

   public static boolean spr_u2023__u2535_(com.spire.presentation.packages.sprfaq arg0, com.spire.presentation.packages.sprjzp arg1) throws java.io.IOException {
      boolean recoveredValue0 = arg0.spr_u2109__u2535_((com.spire.presentation.packages.sprjzp)(arg1));
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprwda spr_u250F__u2534_() {
      com.spire.presentation.packages.sprwda recoveredValue0 = com.spire.presentation.packages.sprfaq.spr_uFE34_;
      return (com.spire.presentation.packages.sprwda)(recoveredValue0);
   }

   private void spr_u2530__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.spreba recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue1 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spreba)(recoveredValue0)).spr_u2018__u00AE_((java.io.File)(recoveredValue1));
      java.util.LinkedHashMap recoveredValue2 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
      java.util.Collection recoveredValue3 = ((java.util.LinkedHashMap)(recoveredValue2)).values();
      java.util.Iterator recoveredValue4 = ((java.util.Collection)(recoveredValue3)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
            com.spire.presentation.packages.sprjzp recoveredValue9 = (com.spire.presentation.packages.sprjzp)(recoveredValue8);
            com.spire.presentation.packages.sprjzp recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprwdq recoveredValue11 = com.spire.presentation.packages.sprjzp.spr_u2516__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue9));
            if (recoveredValue11 != null) {
               com.spire.presentation.packages.sprwdq recoveredValue12 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue10), (com.spire.presentation.packages.sprwdq)(null));
               int recoveredValue13 = 0;
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               looprecoveredValue16: while (true) {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
                  if (recoveredValue15 >= recoveredValue17) {
                     ((java.util.Iterator)(recoveredValue5)).remove();
                     continue looprecoveredValue6;
                  } else {
                     com.spire.presentation.packages.spreba recoveredValue18 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     java.io.File[] recoveredValue19 = com.spire.presentation.packages.sprjzp.spr_u322B__u20E1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue10));
                     java.io.File recoveredValue20 = recoveredValue19[recoveredValue14];
                     ((com.spire.presentation.packages.spreba)(recoveredValue18)).spr_u2018__u00AE_((java.io.File)(recoveredValue20));
                     com.spire.presentation.packages.spreba recoveredValue21 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     java.io.File[] recoveredValue22 = com.spire.presentation.packages.sprjzp.spr_u215D__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue10));
                     int recoveredValue23 = recoveredValue14 + (1);
                     java.io.File recoveredValue24 = recoveredValue22[recoveredValue14];
                     ((com.spire.presentation.packages.spreba)(recoveredValue21)).spr_u2018__u00AE_((java.io.File)(recoveredValue24));
                     int recoveredValue25 = (int)(recoveredValue23);
                     int recoveredValue26 = (int)(recoveredValue23);
                     recoveredValue14 = recoveredValue25;
                     recoveredValue15 = recoveredValue26;
                     continue looprecoveredValue16;
                  }
               }
            } else {
               int recoveredValue27 = 0;
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(0);
               looprecoveredValue30: while (true) {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
                  if (recoveredValue29 >= recoveredValue31) {
                     continue looprecoveredValue6;
                  } else {
                     long recoveredValue32 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                     long[] recoveredValue33 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue10));
                     int recoveredValue34 = recoveredValue28 + (1);
                     long recoveredValue35 = recoveredValue33[recoveredValue28];
                     long recoveredValue36 = (recoveredValue32 + recoveredValue35);
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_ = recoveredValue36;
                     int recoveredValue37 = (int)(recoveredValue34);
                     int recoveredValue38 = (int)(recoveredValue34);
                     recoveredValue28 = recoveredValue37;
                     recoveredValue29 = recoveredValue38;
                     continue looprecoveredValue30;
                  }
               }
            }
         }
      }
   }

   private synchronized void spr_u2545__u2535_(com.spire.presentation.packages.sprwdq arg0, boolean arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprjzp recoveredValue0 = com.spire.presentation.packages.sprwdq.spr_u258E__u2535_((com.spire.presentation.packages.sprwdq)(arg0));
      com.spire.presentation.packages.sprjzp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprwdq recoveredValue2 = com.spire.presentation.packages.sprjzp.spr_u2516__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue0));
      if (!(((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(arg0)))) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException();
         throw recoveredValue4;
      }
      if ((arg1 ? 1 : 0) == 0) {
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
            if (recoveredValue7 >= recoveredValue9) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_;
               int recoveredValue11 = (recoveredValue10 + 1);
               ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_ = recoveredValue11;
               com.spire.presentation.packages.sprwdq recoveredValue12 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (com.spire.presentation.packages.sprwdq)(null));
               boolean recoveredValue13 = com.spire.presentation.packages.sprjzp.spr_u215F__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
               int recoveredValue14 = ((recoveredValue13 ? 1 : 0) | (arg1 ? 1 : 0));
               if (recoveredValue14 == 0) {
                  java.util.LinkedHashMap recoveredValue15 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                  java.lang.String recoveredValue16 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  java.lang.Object recoveredValue17 = ((java.util.LinkedHashMap)(recoveredValue15)).remove((java.lang.Object)(recoveredValue16));
                  com.spire.presentation.packages.sprhla recoveredValue18 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  java.lang.String recoveredValue19 = "REMOVE";
                  com.spire.presentation.packages.sprhla recoveredValue20 = ((com.spire.presentation.packages.sprhla)(recoveredValue18)).spr_u250D__u00AE_((java.lang.String)(recoveredValue19));
                  com.spire.presentation.packages.sprhla recoveredValue21 = ((com.spire.presentation.packages.sprhla)(recoveredValue20)).spr_u2592__u00A9_((int)(32));
                  com.spire.presentation.packages.sprhla recoveredValue22 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  java.lang.String recoveredValue23 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  com.spire.presentation.packages.sprhla recoveredValue24 = ((com.spire.presentation.packages.sprhla)(recoveredValue22)).spr_u250D__u00AE_((java.lang.String)(recoveredValue23));
                  com.spire.presentation.packages.sprhla recoveredValue25 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  com.spire.presentation.packages.sprhla recoveredValue26 = ((com.spire.presentation.packages.sprhla)(recoveredValue25)).spr_u2592__u00A9_((int)(10));
                  com.spire.presentation.packages.sprhla recoveredValue27 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  ((com.spire.presentation.packages.sprhla)(recoveredValue27)).flush();
                  long recoveredValue28 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                  long recoveredValue29 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                  int recoveredValue30 = (recoveredValue28 > recoveredValue29 ? 1 : recoveredValue28 == recoveredValue29 ? 0 : -1);
                  if (recoveredValue30 > 0) {
                     java.util.concurrent.Executor recoveredValue31 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                     java.lang.Runnable recoveredValue32 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                     ((java.util.concurrent.Executor)(recoveredValue31)).execute((java.lang.Runnable)(recoveredValue32));
                     return;
                  } else {
                     boolean recoveredValue33 = this.spr_u244A__u2534_();
                     if ((recoveredValue33 ? 1 : 0) == 0) {
                        return;
                     } else {
                        java.util.concurrent.Executor recoveredValue34 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                        java.lang.Runnable recoveredValue35 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                        ((java.util.concurrent.Executor)(recoveredValue34)).execute((java.lang.Runnable)(recoveredValue35));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue36 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprhla recoveredValue37 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  java.lang.String recoveredValue38 = "CLEAN";
                  com.spire.presentation.packages.sprhla recoveredValue39 = ((com.spire.presentation.packages.sprhla)(recoveredValue37)).spr_u250D__u00AE_((java.lang.String)(recoveredValue38));
                  com.spire.presentation.packages.sprhla recoveredValue40 = ((com.spire.presentation.packages.sprhla)(recoveredValue39)).spr_u2592__u00A9_((int)(32));
                  com.spire.presentation.packages.sprhla recoveredValue41 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  java.lang.String recoveredValue42 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  com.spire.presentation.packages.sprhla recoveredValue43 = ((com.spire.presentation.packages.sprhla)(recoveredValue41)).spr_u250D__u00AE_((java.lang.String)(recoveredValue42));
                  com.spire.presentation.packages.sprhla recoveredValue44 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  ((com.spire.presentation.packages.sprjzp)(recoveredValue1)).spr_u258C__u2535_((com.spire.presentation.packages.sprhla)(recoveredValue44));
                  com.spire.presentation.packages.sprhla recoveredValue45 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                  com.spire.presentation.packages.sprhla recoveredValue46 = ((com.spire.presentation.packages.sprhla)(recoveredValue45)).spr_u2592__u00A9_((int)(10));
                  if ((arg1 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprhla recoveredValue47 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     ((com.spire.presentation.packages.sprhla)(recoveredValue47)).flush();
                     long recoveredValue48 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                     long recoveredValue49 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                     int recoveredValue50 = (recoveredValue48 > recoveredValue49 ? 1 : recoveredValue48 == recoveredValue49 ? 0 : -1);
                     if (recoveredValue50 > 0) {
                        java.util.concurrent.Executor recoveredValue51 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                        java.lang.Runnable recoveredValue52 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                        ((java.util.concurrent.Executor)(recoveredValue51)).execute((java.lang.Runnable)(recoveredValue52));
                        return;
                     } else {
                        boolean recoveredValue53 = this.spr_u244A__u2534_();
                        if ((recoveredValue53 ? 1 : 0) == 0) {
                           return;
                        } else {
                           java.util.concurrent.Executor recoveredValue54 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                           java.lang.Runnable recoveredValue55 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                           ((java.util.concurrent.Executor)(recoveredValue54)).execute((java.lang.Runnable)(recoveredValue55));
                           return;
                        }
                     }
                  } else {
                     long recoveredValue56 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_;
                     long recoveredValue57 = (recoveredValue56 + 1L);
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_ = recoveredValue57;
                     long recoveredValue58 = com.spire.presentation.packages.sprjzp.spr_u250B__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (long)(recoveredValue56));
                     com.spire.presentation.packages.sprhla recoveredValue59 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     ((com.spire.presentation.packages.sprhla)(recoveredValue59)).flush();
                     long recoveredValue60 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                     long recoveredValue61 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                     int recoveredValue62 = (recoveredValue60 > recoveredValue61 ? 1 : recoveredValue60 == recoveredValue61 ? 0 : -1);
                     if (recoveredValue62 > 0) {
                        java.util.concurrent.Executor recoveredValue63 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                        java.lang.Runnable recoveredValue64 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                        ((java.util.concurrent.Executor)(recoveredValue63)).execute((java.lang.Runnable)(recoveredValue64));
                        return;
                     } else {
                        boolean recoveredValue65 = this.spr_u244A__u2534_();
                        if ((recoveredValue65 ? 1 : 0) == 0) {
                           return;
                        } else {
                           java.util.concurrent.Executor recoveredValue66 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                           java.lang.Runnable recoveredValue67 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                           ((java.util.concurrent.Executor)(recoveredValue66)).execute((java.lang.Runnable)(recoveredValue67));
                           return;
                        }
                     }
                  }
               }
            } else {
               java.io.File[] recoveredValue68 = com.spire.presentation.packages.sprjzp.spr_u215D__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
               java.io.File recoveredValue69 = recoveredValue68[recoveredValue6];
               java.io.File recoveredValue70 = recoveredValue69;
               if ((arg1 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spreba recoveredValue71 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                  ((com.spire.presentation.packages.spreba)(recoveredValue71)).spr_u2018__u00AE_((java.io.File)(recoveredValue70));
                  int recoveredValue72 = recoveredValue6 + (1);
                  int recoveredValue73 = (int)(recoveredValue72);
                  int recoveredValue74 = (int)(recoveredValue72);
                  recoveredValue6 = recoveredValue73;
                  recoveredValue7 = recoveredValue74;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.spreba recoveredValue75 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                  boolean recoveredValue76 = ((com.spire.presentation.packages.spreba)(recoveredValue75)).spr_u253C__u00AE_((java.io.File)(recoveredValue70));
                  if ((recoveredValue76 ? 1 : 0) == 0) {
                     int recoveredValue77 = recoveredValue6 + (1);
                     int recoveredValue78 = (int)(recoveredValue77);
                     int recoveredValue79 = (int)(recoveredValue77);
                     recoveredValue6 = recoveredValue78;
                     recoveredValue7 = recoveredValue79;
                     continue looprecoveredValue8;
                  } else {
                     java.io.File[] recoveredValue80 = com.spire.presentation.packages.sprjzp.spr_u322B__u20E1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     java.io.File recoveredValue81 = recoveredValue80[recoveredValue6];
                     java.io.File recoveredValue82 = recoveredValue81;
                     com.spire.presentation.packages.spreba recoveredValue83 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.spreba)(recoveredValue83)).spr_u2594__u00A9_((java.io.File)(recoveredValue70), (java.io.File)(recoveredValue82));
                     long[] recoveredValue84 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     long recoveredValue85 = recoveredValue84[recoveredValue6];
                     long recoveredValue86 = recoveredValue85;
                     com.spire.presentation.packages.spreba recoveredValue87 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     long recoveredValue88 = ((com.spire.presentation.packages.spreba)(recoveredValue87)).spr_u322C__u20DD__u00A9_((java.io.File)(recoveredValue82));
                     long recoveredValue89 = recoveredValue88;
                     long[] recoveredValue90 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     recoveredValue90[recoveredValue6] = recoveredValue89;
                     long recoveredValue91 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                     long recoveredValue92 = (recoveredValue91 - recoveredValue86);
                     long recoveredValue93 = (recoveredValue92 + recoveredValue89);
                     ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_ = recoveredValue93;
                     int recoveredValue94 = recoveredValue6 + (1);
                     int recoveredValue95 = (int)(recoveredValue94);
                     int recoveredValue96 = (int)(recoveredValue94);
                     recoveredValue6 = recoveredValue95;
                     recoveredValue7 = recoveredValue96;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      } else {
         boolean recoveredValue97 = com.spire.presentation.packages.sprjzp.spr_u215F__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
         if ((recoveredValue97 ? 1 : 0) != 0) {
            int recoveredValue98 = 0;
            int recoveredValue99 = (int)(recoveredValue98);
            int recoveredValue100 = (int)(0);
            looprecoveredValue101: while (true) {
               int recoveredValue102 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
               if (recoveredValue100 >= recoveredValue102) {
                  int recoveredValue103 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_;
                  int recoveredValue104 = (recoveredValue103 + 1);
                  ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_ = recoveredValue104;
                  com.spire.presentation.packages.sprwdq recoveredValue105 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (com.spire.presentation.packages.sprwdq)(null));
                  boolean recoveredValue106 = com.spire.presentation.packages.sprjzp.spr_u215F__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  int recoveredValue107 = ((recoveredValue106 ? 1 : 0) | (arg1 ? 1 : 0));
                  if (recoveredValue107 == 0) {
                     java.util.LinkedHashMap recoveredValue108 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                     java.lang.String recoveredValue109 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     java.lang.Object recoveredValue110 = ((java.util.LinkedHashMap)(recoveredValue108)).remove((java.lang.Object)(recoveredValue109));
                     com.spire.presentation.packages.sprhla recoveredValue111 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     java.lang.String recoveredValue112 = "REMOVE";
                     com.spire.presentation.packages.sprhla recoveredValue113 = ((com.spire.presentation.packages.sprhla)(recoveredValue111)).spr_u250D__u00AE_((java.lang.String)(recoveredValue112));
                     com.spire.presentation.packages.sprhla recoveredValue114 = ((com.spire.presentation.packages.sprhla)(recoveredValue113)).spr_u2592__u00A9_((int)(32));
                     com.spire.presentation.packages.sprhla recoveredValue115 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     java.lang.String recoveredValue116 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     com.spire.presentation.packages.sprhla recoveredValue117 = ((com.spire.presentation.packages.sprhla)(recoveredValue115)).spr_u250D__u00AE_((java.lang.String)(recoveredValue116));
                     com.spire.presentation.packages.sprhla recoveredValue118 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     com.spire.presentation.packages.sprhla recoveredValue119 = ((com.spire.presentation.packages.sprhla)(recoveredValue118)).spr_u2592__u00A9_((int)(10));
                     com.spire.presentation.packages.sprhla recoveredValue120 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     ((com.spire.presentation.packages.sprhla)(recoveredValue120)).flush();
                     long recoveredValue121 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                     long recoveredValue122 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                     int recoveredValue123 = (recoveredValue121 > recoveredValue122 ? 1 : recoveredValue121 == recoveredValue122 ? 0 : -1);
                     if (recoveredValue123 > 0) {
                        java.util.concurrent.Executor recoveredValue124 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                        java.lang.Runnable recoveredValue125 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                        ((java.util.concurrent.Executor)(recoveredValue124)).execute((java.lang.Runnable)(recoveredValue125));
                        return;
                     } else {
                        boolean recoveredValue126 = this.spr_u244A__u2534_();
                        if ((recoveredValue126 ? 1 : 0) == 0) {
                           return;
                        } else {
                           java.util.concurrent.Executor recoveredValue127 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                           java.lang.Runnable recoveredValue128 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                           ((java.util.concurrent.Executor)(recoveredValue127)).execute((java.lang.Runnable)(recoveredValue128));
                           return;
                        }
                     }
                  } else {
                     boolean recoveredValue129 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprhla recoveredValue130 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     java.lang.String recoveredValue131 = "CLEAN";
                     com.spire.presentation.packages.sprhla recoveredValue132 = ((com.spire.presentation.packages.sprhla)(recoveredValue130)).spr_u250D__u00AE_((java.lang.String)(recoveredValue131));
                     com.spire.presentation.packages.sprhla recoveredValue133 = ((com.spire.presentation.packages.sprhla)(recoveredValue132)).spr_u2592__u00A9_((int)(32));
                     com.spire.presentation.packages.sprhla recoveredValue134 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     java.lang.String recoveredValue135 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                     com.spire.presentation.packages.sprhla recoveredValue136 = ((com.spire.presentation.packages.sprhla)(recoveredValue134)).spr_u250D__u00AE_((java.lang.String)(recoveredValue135));
                     com.spire.presentation.packages.sprhla recoveredValue137 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     ((com.spire.presentation.packages.sprjzp)(recoveredValue1)).spr_u258C__u2535_((com.spire.presentation.packages.sprhla)(recoveredValue137));
                     com.spire.presentation.packages.sprhla recoveredValue138 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                     com.spire.presentation.packages.sprhla recoveredValue139 = ((com.spire.presentation.packages.sprhla)(recoveredValue138)).spr_u2592__u00A9_((int)(10));
                     if ((arg1 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprhla recoveredValue140 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                        ((com.spire.presentation.packages.sprhla)(recoveredValue140)).flush();
                        long recoveredValue141 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                        long recoveredValue142 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                        int recoveredValue143 = (recoveredValue141 > recoveredValue142 ? 1 : recoveredValue141 == recoveredValue142 ? 0 : -1);
                        if (recoveredValue143 > 0) {
                           java.util.concurrent.Executor recoveredValue144 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                           java.lang.Runnable recoveredValue145 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                           ((java.util.concurrent.Executor)(recoveredValue144)).execute((java.lang.Runnable)(recoveredValue145));
                           return;
                        } else {
                           boolean recoveredValue146 = this.spr_u244A__u2534_();
                           if ((recoveredValue146 ? 1 : 0) == 0) {
                              return;
                           } else {
                              java.util.concurrent.Executor recoveredValue147 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                              java.lang.Runnable recoveredValue148 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                              ((java.util.concurrent.Executor)(recoveredValue147)).execute((java.lang.Runnable)(recoveredValue148));
                              return;
                           }
                        }
                     } else {
                        long recoveredValue149 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_;
                        long recoveredValue150 = (recoveredValue149 + 1L);
                        ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_ = recoveredValue150;
                        long recoveredValue151 = com.spire.presentation.packages.sprjzp.spr_u250B__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (long)(recoveredValue149));
                        com.spire.presentation.packages.sprhla recoveredValue152 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                        ((com.spire.presentation.packages.sprhla)(recoveredValue152)).flush();
                        long recoveredValue153 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                        long recoveredValue154 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                        int recoveredValue155 = (recoveredValue153 > recoveredValue154 ? 1 : recoveredValue153 == recoveredValue154 ? 0 : -1);
                        if (recoveredValue155 > 0) {
                           java.util.concurrent.Executor recoveredValue156 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                           java.lang.Runnable recoveredValue157 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                           ((java.util.concurrent.Executor)(recoveredValue156)).execute((java.lang.Runnable)(recoveredValue157));
                           return;
                        } else {
                           boolean recoveredValue158 = this.spr_u244A__u2534_();
                           if ((recoveredValue158 ? 1 : 0) == 0) {
                              return;
                           } else {
                              java.util.concurrent.Executor recoveredValue159 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                              java.lang.Runnable recoveredValue160 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                              ((java.util.concurrent.Executor)(recoveredValue159)).execute((java.lang.Runnable)(recoveredValue160));
                              return;
                           }
                        }
                     }
                  }
               } else {
                  java.io.File[] recoveredValue161 = com.spire.presentation.packages.sprjzp.spr_u215D__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  java.io.File recoveredValue162 = recoveredValue161[recoveredValue99];
                  java.io.File recoveredValue163 = recoveredValue162;
                  if ((arg1 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spreba recoveredValue164 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     ((com.spire.presentation.packages.spreba)(recoveredValue164)).spr_u2018__u00AE_((java.io.File)(recoveredValue163));
                     int recoveredValue165 = recoveredValue99 + (1);
                     int recoveredValue166 = (int)(recoveredValue165);
                     int recoveredValue167 = (int)(recoveredValue165);
                     recoveredValue99 = recoveredValue166;
                     recoveredValue100 = recoveredValue167;
                     continue looprecoveredValue101;
                  } else {
                     com.spire.presentation.packages.spreba recoveredValue168 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                     boolean recoveredValue169 = ((com.spire.presentation.packages.spreba)(recoveredValue168)).spr_u253C__u00AE_((java.io.File)(recoveredValue163));
                     if ((recoveredValue169 ? 1 : 0) == 0) {
                        int recoveredValue170 = recoveredValue99 + (1);
                        int recoveredValue171 = (int)(recoveredValue170);
                        int recoveredValue172 = (int)(recoveredValue170);
                        recoveredValue99 = recoveredValue171;
                        recoveredValue100 = recoveredValue172;
                        continue looprecoveredValue101;
                     } else {
                        java.io.File[] recoveredValue173 = com.spire.presentation.packages.sprjzp.spr_u322B__u20E1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                        java.io.File recoveredValue174 = recoveredValue173[recoveredValue99];
                        java.io.File recoveredValue175 = recoveredValue174;
                        com.spire.presentation.packages.spreba recoveredValue176 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                        ((com.spire.presentation.packages.spreba)(recoveredValue176)).spr_u2594__u00A9_((java.io.File)(recoveredValue163), (java.io.File)(recoveredValue175));
                        long[] recoveredValue177 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                        long recoveredValue178 = recoveredValue177[recoveredValue99];
                        long recoveredValue179 = recoveredValue178;
                        com.spire.presentation.packages.spreba recoveredValue180 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                        long recoveredValue181 = ((com.spire.presentation.packages.spreba)(recoveredValue180)).spr_u322C__u20DD__u00A9_((java.io.File)(recoveredValue175));
                        long recoveredValue182 = recoveredValue181;
                        long[] recoveredValue183 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                        recoveredValue183[recoveredValue99] = recoveredValue182;
                        long recoveredValue184 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                        long recoveredValue185 = (recoveredValue184 - recoveredValue179);
                        long recoveredValue186 = (recoveredValue185 + recoveredValue182);
                        ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_ = recoveredValue186;
                        int recoveredValue187 = recoveredValue99 + (1);
                        int recoveredValue188 = (int)(recoveredValue187);
                        int recoveredValue189 = (int)(recoveredValue187);
                        recoveredValue99 = recoveredValue188;
                        recoveredValue100 = recoveredValue189;
                        continue looprecoveredValue101;
                     }
                  }
               }
            }
         } else {
            int recoveredValue190 = 0;
            int recoveredValue191 = (int)(recoveredValue190);
            int recoveredValue192 = (int)(0);
            looprecoveredValue193: while (true) {
               int recoveredValue194 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
               if (recoveredValue192 >= recoveredValue194) {
                  int recoveredValue195 = 0;
                  int recoveredValue196 = (int)(recoveredValue195);
                  int recoveredValue197 = (int)(0);
                  looprecoveredValue198: while (true) {
                     int recoveredValue199 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
                     if (recoveredValue197 >= recoveredValue199) {
                        int recoveredValue200 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_;
                        int recoveredValue201 = (recoveredValue200 + 1);
                        ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_ = recoveredValue201;
                        com.spire.presentation.packages.sprwdq recoveredValue202 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (com.spire.presentation.packages.sprwdq)(null));
                        boolean recoveredValue203 = com.spire.presentation.packages.sprjzp.spr_u215F__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                        int recoveredValue204 = ((recoveredValue203 ? 1 : 0) | (arg1 ? 1 : 0));
                        if (recoveredValue204 == 0) {
                           java.util.LinkedHashMap recoveredValue205 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                           java.lang.String recoveredValue206 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                           java.lang.Object recoveredValue207 = ((java.util.LinkedHashMap)(recoveredValue205)).remove((java.lang.Object)(recoveredValue206));
                           com.spire.presentation.packages.sprhla recoveredValue208 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           java.lang.String recoveredValue209 = "REMOVE";
                           com.spire.presentation.packages.sprhla recoveredValue210 = ((com.spire.presentation.packages.sprhla)(recoveredValue208)).spr_u250D__u00AE_((java.lang.String)(recoveredValue209));
                           com.spire.presentation.packages.sprhla recoveredValue211 = ((com.spire.presentation.packages.sprhla)(recoveredValue210)).spr_u2592__u00A9_((int)(32));
                           com.spire.presentation.packages.sprhla recoveredValue212 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           java.lang.String recoveredValue213 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                           com.spire.presentation.packages.sprhla recoveredValue214 = ((com.spire.presentation.packages.sprhla)(recoveredValue212)).spr_u250D__u00AE_((java.lang.String)(recoveredValue213));
                           com.spire.presentation.packages.sprhla recoveredValue215 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           com.spire.presentation.packages.sprhla recoveredValue216 = ((com.spire.presentation.packages.sprhla)(recoveredValue215)).spr_u2592__u00A9_((int)(10));
                           com.spire.presentation.packages.sprhla recoveredValue217 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           ((com.spire.presentation.packages.sprhla)(recoveredValue217)).flush();
                           long recoveredValue218 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                           long recoveredValue219 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                           int recoveredValue220 = (recoveredValue218 > recoveredValue219 ? 1 : recoveredValue218 == recoveredValue219 ? 0 : -1);
                           if (recoveredValue220 > 0) {
                              java.util.concurrent.Executor recoveredValue221 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                              java.lang.Runnable recoveredValue222 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                              ((java.util.concurrent.Executor)(recoveredValue221)).execute((java.lang.Runnable)(recoveredValue222));
                              return;
                           } else {
                              boolean recoveredValue223 = this.spr_u244A__u2534_();
                              if ((recoveredValue223 ? 1 : 0) == 0) {
                                 return;
                              } else {
                                 java.util.concurrent.Executor recoveredValue224 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                                 java.lang.Runnable recoveredValue225 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                                 ((java.util.concurrent.Executor)(recoveredValue224)).execute((java.lang.Runnable)(recoveredValue225));
                                 return;
                              }
                           }
                        } else {
                           boolean recoveredValue226 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (boolean)(((1 & 1) != 0)));
                           com.spire.presentation.packages.sprhla recoveredValue227 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           java.lang.String recoveredValue228 = "CLEAN";
                           com.spire.presentation.packages.sprhla recoveredValue229 = ((com.spire.presentation.packages.sprhla)(recoveredValue227)).spr_u250D__u00AE_((java.lang.String)(recoveredValue228));
                           com.spire.presentation.packages.sprhla recoveredValue230 = ((com.spire.presentation.packages.sprhla)(recoveredValue229)).spr_u2592__u00A9_((int)(32));
                           com.spire.presentation.packages.sprhla recoveredValue231 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           java.lang.String recoveredValue232 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                           com.spire.presentation.packages.sprhla recoveredValue233 = ((com.spire.presentation.packages.sprhla)(recoveredValue231)).spr_u250D__u00AE_((java.lang.String)(recoveredValue232));
                           com.spire.presentation.packages.sprhla recoveredValue234 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           ((com.spire.presentation.packages.sprjzp)(recoveredValue1)).spr_u258C__u2535_((com.spire.presentation.packages.sprhla)(recoveredValue234));
                           com.spire.presentation.packages.sprhla recoveredValue235 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                           com.spire.presentation.packages.sprhla recoveredValue236 = ((com.spire.presentation.packages.sprhla)(recoveredValue235)).spr_u2592__u00A9_((int)(10));
                           if ((arg1 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprhla recoveredValue237 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                              ((com.spire.presentation.packages.sprhla)(recoveredValue237)).flush();
                              long recoveredValue238 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                              long recoveredValue239 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                              int recoveredValue240 = (recoveredValue238 > recoveredValue239 ? 1 : recoveredValue238 == recoveredValue239 ? 0 : -1);
                              if (recoveredValue240 > 0) {
                                 java.util.concurrent.Executor recoveredValue241 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                                 java.lang.Runnable recoveredValue242 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                                 ((java.util.concurrent.Executor)(recoveredValue241)).execute((java.lang.Runnable)(recoveredValue242));
                                 return;
                              } else {
                                 boolean recoveredValue243 = this.spr_u244A__u2534_();
                                 if ((recoveredValue243 ? 1 : 0) == 0) {
                                    return;
                                 } else {
                                    java.util.concurrent.Executor recoveredValue244 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                                    java.lang.Runnable recoveredValue245 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                                    ((java.util.concurrent.Executor)(recoveredValue244)).execute((java.lang.Runnable)(recoveredValue245));
                                    return;
                                 }
                              }
                           } else {
                              long recoveredValue246 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_;
                              long recoveredValue247 = (recoveredValue246 + 1L);
                              ((com.spire.presentation.packages.sprfaq)(this)).spr_u00A9_ = recoveredValue247;
                              long recoveredValue248 = com.spire.presentation.packages.sprjzp.spr_u250B__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue1), (long)(recoveredValue246));
                              com.spire.presentation.packages.sprhla recoveredValue249 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
                              ((com.spire.presentation.packages.sprhla)(recoveredValue249)).flush();
                              long recoveredValue250 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                              long recoveredValue251 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224C_;
                              int recoveredValue252 = (recoveredValue250 > recoveredValue251 ? 1 : recoveredValue250 == recoveredValue251 ? 0 : -1);
                              if (recoveredValue252 > 0) {
                                 java.util.concurrent.Executor recoveredValue253 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                                 java.lang.Runnable recoveredValue254 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                                 ((java.util.concurrent.Executor)(recoveredValue253)).execute((java.lang.Runnable)(recoveredValue254));
                                 return;
                              } else {
                                 boolean recoveredValue255 = this.spr_u244A__u2534_();
                                 if ((recoveredValue255 ? 1 : 0) == 0) {
                                    return;
                                 } else {
                                    java.util.concurrent.Executor recoveredValue256 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2020_;
                                    java.lang.Runnable recoveredValue257 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201D_;
                                    ((java.util.concurrent.Executor)(recoveredValue256)).execute((java.lang.Runnable)(recoveredValue257));
                                    return;
                                 }
                              }
                           }
                        }
                     } else {
                        java.io.File[] recoveredValue258 = com.spire.presentation.packages.sprjzp.spr_u215D__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                        java.io.File recoveredValue259 = recoveredValue258[recoveredValue196];
                        java.io.File recoveredValue260 = recoveredValue259;
                        if ((arg1 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.spreba recoveredValue261 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                           ((com.spire.presentation.packages.spreba)(recoveredValue261)).spr_u2018__u00AE_((java.io.File)(recoveredValue260));
                           int recoveredValue262 = recoveredValue196 + (1);
                           int recoveredValue263 = (int)(recoveredValue262);
                           int recoveredValue264 = (int)(recoveredValue262);
                           recoveredValue196 = recoveredValue263;
                           recoveredValue197 = recoveredValue264;
                           continue looprecoveredValue198;
                        } else {
                           com.spire.presentation.packages.spreba recoveredValue265 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                           boolean recoveredValue266 = ((com.spire.presentation.packages.spreba)(recoveredValue265)).spr_u253C__u00AE_((java.io.File)(recoveredValue260));
                           if ((recoveredValue266 ? 1 : 0) == 0) {
                              int recoveredValue267 = recoveredValue196 + (1);
                              int recoveredValue268 = (int)(recoveredValue267);
                              int recoveredValue269 = (int)(recoveredValue267);
                              recoveredValue196 = recoveredValue268;
                              recoveredValue197 = recoveredValue269;
                              continue looprecoveredValue198;
                           } else {
                              java.io.File[] recoveredValue270 = com.spire.presentation.packages.sprjzp.spr_u322B__u20E1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                              java.io.File recoveredValue271 = recoveredValue270[recoveredValue196];
                              java.io.File recoveredValue272 = recoveredValue271;
                              com.spire.presentation.packages.spreba recoveredValue273 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                              ((com.spire.presentation.packages.spreba)(recoveredValue273)).spr_u2594__u00A9_((java.io.File)(recoveredValue260), (java.io.File)(recoveredValue272));
                              long[] recoveredValue274 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                              long recoveredValue275 = recoveredValue274[recoveredValue196];
                              long recoveredValue276 = recoveredValue275;
                              com.spire.presentation.packages.spreba recoveredValue277 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                              long recoveredValue278 = ((com.spire.presentation.packages.spreba)(recoveredValue277)).spr_u322C__u20DD__u00A9_((java.io.File)(recoveredValue272));
                              long recoveredValue279 = recoveredValue278;
                              long[] recoveredValue280 = com.spire.presentation.packages.sprjzp.spr_u257E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                              recoveredValue280[recoveredValue196] = recoveredValue279;
                              long recoveredValue281 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_;
                              long recoveredValue282 = (recoveredValue281 - recoveredValue276);
                              long recoveredValue283 = (recoveredValue282 + recoveredValue279);
                              ((com.spire.presentation.packages.sprfaq)(this)).spr_u2122_ = recoveredValue283;
                              int recoveredValue284 = recoveredValue196 + (1);
                              int recoveredValue285 = (int)(recoveredValue284);
                              int recoveredValue286 = (int)(recoveredValue284);
                              recoveredValue196 = recoveredValue285;
                              recoveredValue197 = recoveredValue286;
                              continue looprecoveredValue198;
                           }
                        }
                     }
                  }
               } else {
                  boolean[] recoveredValue287 = com.spire.presentation.packages.sprwdq.spr_u233B__u2535_((com.spire.presentation.packages.sprwdq)(arg0));
                  boolean recoveredValue288 = recoveredValue287[recoveredValue191];
                  if (!((recoveredValue288 ? 1 : 0) != 0)) {
                     ((com.spire.presentation.packages.sprwdq)(arg0)).spr_u2109__u00AE_();
                     java.lang.IllegalStateException recoveredValue297 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("^vg\u007fi3saurdvt3u}dai3tzt}7g0pbvqgu3fr|fu3v|b3y}tvh3"))))))))).append((int)(recoveredValue191))))).toString())));
                     throw recoveredValue297;
                  }
                  com.spire.presentation.packages.spreba recoveredValue298 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
                  java.io.File[] recoveredValue299 = com.spire.presentation.packages.sprjzp.spr_u215D__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue1));
                  java.io.File recoveredValue300 = recoveredValue299[recoveredValue191];
                  boolean recoveredValue301 = ((com.spire.presentation.packages.spreba)(recoveredValue298)).spr_u253C__u00AE_((java.io.File)(recoveredValue300));
                  if (!((recoveredValue301 ? 1 : 0) != 0)) {
                     ((com.spire.presentation.packages.sprwdq)(arg0)).spr_u2109__u00AE_();
                     return;
                  }
                  int recoveredValue302 = recoveredValue191 + (1);
                  int recoveredValue303 = (int)(recoveredValue302);
                  int recoveredValue304 = (int)(recoveredValue302);
                  recoveredValue191 = recoveredValue303;
                  recoveredValue192 = recoveredValue304;
                  continue looprecoveredValue193;
               }
            }
         }
      }
   }

   private synchronized void spr_u2121__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.sprhla recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
      joinrecoveredValue1: {
if (recoveredValue0 == null) {
         
         break joinrecoveredValue1;
      } else {
         com.spire.presentation.packages.sprhla recoveredValue3 = ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_;
         ((com.spire.presentation.packages.sprhla)(recoveredValue3)).close();
         
         break joinrecoveredValue1;
      }
      }
      com.spire.presentation.packages.spreba recoveredValue5 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue6 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwda recoveredValue7 = ((com.spire.presentation.packages.spreba)(recoveredValue5)).spr_u2444__u00AE_((java.io.File)(recoveredValue6));
      com.spire.presentation.packages.sprhla recoveredValue8 = com.spire.presentation.packages.sprvwp.spr_u2595__u252B_((com.spire.presentation.packages.sprwda)(recoveredValue7));
      com.spire.presentation.packages.sprhla recoveredValue9 = recoveredValue8;
      java.util.Iterator recoveredValue50;
      tryExitrecoveredValue10: {
try {
         java.lang.String recoveredValue11 = "libcore.io.DiskLruCache";
         com.spire.presentation.packages.sprhla recoveredValue12 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue11));
         com.spire.presentation.packages.sprhla recoveredValue13 = ((com.spire.presentation.packages.sprhla)(recoveredValue12)).spr_u2592__u00A9_((int)(10));
         java.lang.String recoveredValue14 = "1";
         com.spire.presentation.packages.sprhla recoveredValue15 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue14));
         com.spire.presentation.packages.sprhla recoveredValue16 = ((com.spire.presentation.packages.sprhla)(recoveredValue15)).spr_u2592__u00A9_((int)(10));
         int recoveredValue17 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00B6_;
         long recoveredValue18 = (long)(recoveredValue17);
         com.spire.presentation.packages.sprhla recoveredValue19 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2541__u00AE_((long)(recoveredValue18));
         com.spire.presentation.packages.sprhla recoveredValue20 = ((com.spire.presentation.packages.sprhla)(recoveredValue19)).spr_u2592__u00A9_((int)(10));
         int recoveredValue21 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
         long recoveredValue22 = (long)(recoveredValue21);
         com.spire.presentation.packages.sprhla recoveredValue23 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2541__u00AE_((long)(recoveredValue22));
         com.spire.presentation.packages.sprhla recoveredValue24 = ((com.spire.presentation.packages.sprhla)(recoveredValue23)).spr_u2592__u00A9_((int)(10));
         com.spire.presentation.packages.sprhla recoveredValue25 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2592__u00A9_((int)(10));
         java.util.LinkedHashMap recoveredValue26 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
         java.util.Collection recoveredValue27 = ((java.util.LinkedHashMap)(recoveredValue26)).values();
         java.util.Iterator recoveredValue28 = ((java.util.Collection)(recoveredValue27)).iterator();
         java.util.Iterator recoveredValue29 = recoveredValue28;
         looprecoveredValue30: while (true) {
            boolean recoveredValue31 = ((java.util.Iterator)(recoveredValue29)).hasNext();
            if ((recoveredValue31 ? 1 : 0) == 0) {
               recoveredValue50 = (java.util.Iterator)(recoveredValue29);
               break tryExitrecoveredValue10;
            } else {
               java.lang.Object recoveredValue33 = ((java.util.Iterator)(recoveredValue29)).next();
               com.spire.presentation.packages.sprjzp recoveredValue34 = (com.spire.presentation.packages.sprjzp)((java.lang.Object)(recoveredValue33));
               com.spire.presentation.packages.sprjzp recoveredValue35 = recoveredValue34;
               com.spire.presentation.packages.sprwdq recoveredValue36 = com.spire.presentation.packages.sprjzp.spr_u2516__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue34));
               if (recoveredValue36 == null) {
                  java.lang.String recoveredValue37 = "CLEAN";
                  com.spire.presentation.packages.sprhla recoveredValue38 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue37));
                  com.spire.presentation.packages.sprhla recoveredValue39 = ((com.spire.presentation.packages.sprhla)(recoveredValue38)).spr_u2592__u00A9_((int)(32));
                  java.lang.String recoveredValue40 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue35));
                  com.spire.presentation.packages.sprhla recoveredValue41 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue40));
                  ((com.spire.presentation.packages.sprjzp)(recoveredValue35)).spr_u258C__u2535_((com.spire.presentation.packages.sprhla)(recoveredValue9));
                  com.spire.presentation.packages.sprhla recoveredValue42 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2592__u00A9_((int)(10));
                  continue looprecoveredValue30;
               } else {
                  java.lang.String recoveredValue43 = "DIRTY";
                  com.spire.presentation.packages.sprhla recoveredValue44 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue43));
                  com.spire.presentation.packages.sprhla recoveredValue45 = ((com.spire.presentation.packages.sprhla)(recoveredValue44)).spr_u2592__u00A9_((int)(32));
                  java.lang.String recoveredValue46 = com.spire.presentation.packages.sprjzp.spr_u2103__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue35));
                  com.spire.presentation.packages.sprhla recoveredValue47 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u250D__u00AE_((java.lang.String)(recoveredValue46));
                  com.spire.presentation.packages.sprhla recoveredValue48 = ((com.spire.presentation.packages.sprhla)(recoveredValue9)).spr_u2592__u00A9_((int)(10));
                  continue looprecoveredValue30;
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue49) {
         ((com.spire.presentation.packages.sprhla)(recoveredValue9)).close();
         throw recoveredValue49;
      }
      }
      ((com.spire.presentation.packages.sprhla)(recoveredValue9)).close();
      com.spire.presentation.packages.spreba recoveredValue51 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue52 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
      boolean recoveredValue53 = ((com.spire.presentation.packages.spreba)(recoveredValue51)).spr_u253C__u00AE_((java.io.File)(recoveredValue52));
      joinrecoveredValue54: {
if ((recoveredValue53 ? 1 : 0) == 0) {
         
         break joinrecoveredValue54;
      } else {
         com.spire.presentation.packages.spreba recoveredValue56 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
         java.io.File recoveredValue57 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
         java.io.File recoveredValue58 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
         ((com.spire.presentation.packages.spreba)(recoveredValue56)).spr_u2594__u00A9_((java.io.File)(recoveredValue57), (java.io.File)(recoveredValue58));
         
         break joinrecoveredValue54;
      }
      }
      com.spire.presentation.packages.spreba recoveredValue60 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue61 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2031_;
      java.io.File recoveredValue62 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
      ((com.spire.presentation.packages.spreba)(recoveredValue60)).spr_u2594__u00A9_((java.io.File)(recoveredValue61), (java.io.File)(recoveredValue62));
      com.spire.presentation.packages.spreba recoveredValue63 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue64 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u201C_;
      ((com.spire.presentation.packages.spreba)(recoveredValue63)).spr_u2018__u00AE_((java.io.File)(recoveredValue64));
      com.spire.presentation.packages.sprhla recoveredValue65 = this.spr_u258A__u2535_();
      ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_ = recoveredValue65;
      ((com.spire.presentation.packages.sprfaq)(this)).spr_u2022_ = ((0 & 1) != 0);
      return;
   }

   private com.spire.presentation.packages.sprhla spr_u258A__u2535_() throws java.io.FileNotFoundException {
      com.spire.presentation.packages.spreba recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue1 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
      com.spire.presentation.packages.sprwda recoveredValue2 = ((com.spire.presentation.packages.spreba)(recoveredValue0)).spr_u215C__u00A9_((java.io.File)(recoveredValue1));
      com.spire.presentation.packages.sprwda recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprihq recoveredValue5 = new com.spire.presentation.packages.sprihq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprwda)(recoveredValue3));
      com.spire.presentation.packages.sprhla recoveredValue6 = com.spire.presentation.packages.sprvwp.spr_u2595__u252B_((com.spire.presentation.packages.sprwda)(recoveredValue5));
      return (com.spire.presentation.packages.sprhla)(recoveredValue6);
   }

   private void spr_u2528__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.spreba recoveredValue0 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u224B_;
      java.io.File recoveredValue1 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u2018_;
      com.spire.presentation.packages.sprrca recoveredValue2 = ((com.spire.presentation.packages.spreba)(recoveredValue0)).spr_u2586__u00AE_((java.io.File)(recoveredValue1));
      com.spire.presentation.packages.sprsia recoveredValue3 = com.spire.presentation.packages.sprvwp.spr_u2021__u2535_((com.spire.presentation.packages.sprrca)(recoveredValue2));
      com.spire.presentation.packages.sprsia recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue163;
      java.lang.String recoveredValue164;
      java.lang.String recoveredValue165;
      java.lang.String recoveredValue166;
      java.lang.String recoveredValue167;
      int recoveredValue168;
      java.io.EOFException recoveredValue169;
      java.lang.String recoveredValue170;
      java.lang.String recoveredValue171;
      java.lang.String recoveredValue172;
      java.lang.String recoveredValue173;
      java.lang.String recoveredValue174;
      int recoveredValue175;
      java.io.EOFException recoveredValue176;
      tryExitrecoveredValue5: {
tryExitrecoveredValue6: {
try {
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
         java.lang.String recoveredValue8 = recoveredValue7;
         java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
         java.lang.String recoveredValue10 = recoveredValue9;
         java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
         java.lang.String recoveredValue12 = recoveredValue11;
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
         java.lang.String recoveredValue14 = recoveredValue13;
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
         java.lang.String recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = "libcore.io.DiskLruCache";
         boolean recoveredValue18 = ((java.lang.String)(recoveredValue17)).equals((java.lang.Object)(recoveredValue8));
         if ((recoveredValue18 ? 1 : 0) == 0) {
            java.io.IOException recoveredValue41 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("~CnU{HhYnI+GdXyCjA+EnLoHy\u0017+v"))))))))).append((java.lang.String)(recoveredValue8))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue10))))).append((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("'\r"))))))))).append((java.lang.String)(recoveredValue14))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue16))))).append((java.lang.String)(("]")))))).toString())));
            throw recoveredValue41;
         } else {
            java.lang.String recoveredValue42 = "1";
            boolean recoveredValue43 = ((java.lang.String)(recoveredValue42)).equals((java.lang.Object)(recoveredValue10));
            if ((recoveredValue43 ? 1 : 0) == 0) {
               java.io.IOException recoveredValue66 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("~CnU{HhYnI+GdXyCjA+EnLoHy\u0017+v"))))))))).append((java.lang.String)(recoveredValue8))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue10))))).append((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("'\r"))))))))).append((java.lang.String)(recoveredValue14))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue16))))).append((java.lang.String)(("]")))))).toString())));
               throw recoveredValue66;
            } else {
               int recoveredValue67 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00B6_;
               java.lang.String recoveredValue68 = java.lang.Integer.toString((int)(recoveredValue67));
               boolean recoveredValue69 = ((java.lang.String)(recoveredValue68)).equals((java.lang.Object)(recoveredValue12));
               if ((recoveredValue69 ? 1 : 0) == 0) {
                  java.io.IOException recoveredValue92 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("~CnU{HhYnI+GdXyCjA+EnLoHy\u0017+v"))))))))).append((java.lang.String)(recoveredValue8))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue10))))).append((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("'\r"))))))))).append((java.lang.String)(recoveredValue14))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue16))))).append((java.lang.String)(("]")))))).toString())));
                  throw recoveredValue92;
               } else {
                  int recoveredValue93 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u222E_;
                  java.lang.String recoveredValue94 = java.lang.Integer.toString((int)(recoveredValue93));
                  boolean recoveredValue95 = ((java.lang.String)(recoveredValue94)).equals((java.lang.Object)(recoveredValue14));
                  if ((recoveredValue95 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue118 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("~CnU{HhYnI+GdXyCjA+EnLoHy\u0017+v"))))))))).append((java.lang.String)(recoveredValue8))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue10))))).append((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("'\r"))))))))).append((java.lang.String)(recoveredValue14))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue16))))).append((java.lang.String)(("]")))))).toString())));
                     throw recoveredValue118;
                  } else {
                     java.lang.String recoveredValue119 = "";
                     boolean recoveredValue120 = ((java.lang.String)(recoveredValue119)).equals((java.lang.Object)(recoveredValue16));
                     if (!((recoveredValue120 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue143 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("~CnU{HhYnI+GdXyCjA+EnLoHy\u0017+v"))))))))).append((java.lang.String)(recoveredValue8))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue10))))).append((java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("'\r"))))))))).append((java.lang.String)(recoveredValue14))))).append((java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("<3"))))))))).append((java.lang.String)(recoveredValue16))))).append((java.lang.String)(("]")))))).toString())));
                        throw recoveredValue143;
                     }
                     int recoveredValue144 = 0;
                     int recoveredValue145 = (int)(recoveredValue144);
                     com.spire.presentation.packages.sprfaq recoveredValue146 = (com.spire.presentation.packages.sprfaq)(this);
                     looprecoveredValue147: while (true) {
                        int recoveredValue148 = (int)(recoveredValue145);
                        try {
                           java.lang.String recoveredValue149 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u252B__u00A9_();
                           recoveredValue146.spr_u21AE__u2534_((java.lang.String)(recoveredValue149));
                           int recoveredValue150 = recoveredValue145 + (1);
                           recoveredValue148 = (int)(recoveredValue150);
                           int recoveredValue151 = (int)(recoveredValue150);
                           com.spire.presentation.packages.sprfaq recoveredValue152 = (com.spire.presentation.packages.sprfaq)(this);
                           recoveredValue145 = recoveredValue151;
                           recoveredValue146 = recoveredValue152;
                           continue looprecoveredValue147;
                        } catch (java.io.EOFException recoveredValue153) {
                           int recoveredValue154 = recoveredValue148;
                           java.util.LinkedHashMap recoveredValue155 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
                           int recoveredValue156 = ((java.util.LinkedHashMap)(recoveredValue155)).size();
                           int recoveredValue157 = (recoveredValue154 - recoveredValue156);
                           ((com.spire.presentation.packages.sprfaq)(this)).spr_u2021_ = recoveredValue157;
                           boolean recoveredValue158 = ((com.spire.presentation.packages.sprsia)(recoveredValue4)).spr_u2550__u00A9_();
                           if ((recoveredValue158 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprhla recoveredValue159 = this.spr_u258A__u2535_();
                              ((com.spire.presentation.packages.sprfaq)(this)).spr_uFE3C_ = recoveredValue159;
                              recoveredValue163 = (java.lang.String)(recoveredValue8);
recoveredValue164 = (java.lang.String)(recoveredValue10);
recoveredValue165 = (java.lang.String)(recoveredValue12);
recoveredValue166 = (java.lang.String)(recoveredValue14);
recoveredValue167 = (java.lang.String)(recoveredValue16);
recoveredValue168 = (int)(recoveredValue154);
recoveredValue169 = (java.io.EOFException)(recoveredValue153);
                              break tryExitrecoveredValue5;
                           } else {
                              this.spr_u2121__u2535_();
                              recoveredValue170 = (java.lang.String)(recoveredValue8);
recoveredValue171 = (java.lang.String)(recoveredValue10);
recoveredValue172 = (java.lang.String)(recoveredValue12);
recoveredValue173 = (java.lang.String)(recoveredValue14);
recoveredValue174 = (java.lang.String)(recoveredValue16);
recoveredValue175 = (int)(recoveredValue154);
recoveredValue176 = (java.io.EOFException)(recoveredValue153);
                              break tryExitrecoveredValue6;
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (java.lang.Throwable recoveredValue162) {
         com.spire.presentation.packages.sprtpp.spr_u25A1__u2535_((java.io.Closeable)(recoveredValue4));
         throw recoveredValue162;
      }
      }
      com.spire.presentation.packages.sprtpp.spr_u25A1__u2535_((java.io.Closeable)(recoveredValue4));
      return;

      }
      com.spire.presentation.packages.sprtpp.spr_u25A1__u2535_((java.io.Closeable)(recoveredValue4));
      return;

   }

   private void spr_u21AE__u2534_(java.lang.String arg0) throws java.io.IOException {
      int recoveredValue0 = ((java.lang.String)(arg0)).indexOf((int)(32));
      int recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 != -1)) {
         java.io.IOException recoveredValue10 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjth.spr_u2156__u201C_((java.lang.String)(("XeHs]nN\u007fHo\raB~_eLg\rgDeH1\r"))))))))).append((java.lang.String)(arg0))))).toString())));
         throw recoveredValue10;
      }
      int recoveredValue11 = (recoveredValue1 + 1);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((java.lang.String)(arg0)).indexOf((int)(32), (int)(recoveredValue12));
      int recoveredValue14 = recoveredValue13;
      if (recoveredValue13 != -1) {
         java.lang.String recoveredValue15 = ((java.lang.String)(arg0)).substring((int)(recoveredValue12), (int)(recoveredValue14));
         java.lang.String recoveredValue16 = recoveredValue15;
         java.util.LinkedHashMap recoveredValue17 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
         java.lang.Object recoveredValue18 = ((java.util.LinkedHashMap)(recoveredValue17)).get((java.lang.Object)(recoveredValue16));
         com.spire.presentation.packages.sprjzp recoveredValue19 = (com.spire.presentation.packages.sprjzp)((java.lang.Object)(recoveredValue18));
         com.spire.presentation.packages.sprjzp recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprjzp recoveredValue29;
         joinrecoveredValue21: {
   if (recoveredValue19 != null) {
            recoveredValue29 = (com.spire.presentation.packages.sprjzp)(recoveredValue20);
            break joinrecoveredValue21;
         } else {
            com.spire.presentation.packages.sprjzp recoveredValue24 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(recoveredValue16), (com.spire.presentation.packages.sprccq)(null));
            com.spire.presentation.packages.sprjzp recoveredValue25 = recoveredValue24;
            java.util.LinkedHashMap recoveredValue26 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
            java.lang.Object recoveredValue27 = ((java.util.LinkedHashMap)(recoveredValue26)).put((java.lang.Object)(recoveredValue16), (java.lang.Object)(recoveredValue25));
            recoveredValue29 = (com.spire.presentation.packages.sprjzp)(recoveredValue25);
            break joinrecoveredValue21;
         }
         }
         if (recoveredValue14 == -1) {
            if (recoveredValue14 != -1) {
               if (recoveredValue14 != -1) {
                  java.io.IOException recoveredValue38 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue38;
               } else {
                  java.lang.String recoveredValue39 = "READ";
                  int recoveredValue40 = ((java.lang.String)(recoveredValue39)).length();
                  if (recoveredValue1 != recoveredValue40) {
                     java.io.IOException recoveredValue49 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue49;
                  } else {
                     java.lang.String recoveredValue50 = "READ";
                     boolean recoveredValue51 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue50));
                     if (!((recoveredValue51 ? 1 : 0) == 0)) {
                        return;
                     }
                     java.io.IOException recoveredValue60 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue60;
                  }
               }
            } else {
               java.lang.String recoveredValue61 = "DIRTY";
               int recoveredValue62 = ((java.lang.String)(recoveredValue61)).length();
               if (recoveredValue1 != recoveredValue62) {
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue71 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue71;
                  } else {
                     java.lang.String recoveredValue72 = "READ";
                     int recoveredValue73 = ((java.lang.String)(recoveredValue72)).length();
                     if (recoveredValue1 != recoveredValue73) {
                        java.io.IOException recoveredValue82 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue82;
                     } else {
                        java.lang.String recoveredValue83 = "READ";
                        boolean recoveredValue84 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue83));
                        if (!((recoveredValue84 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue93 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue93;
                     }
                  }
               } else {
                  java.lang.String recoveredValue94 = "DIRTY";
                  boolean recoveredValue95 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue94));
                  if (!((recoveredValue95 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprwdq recoveredValue97 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprccq)(null));
                     com.spire.presentation.packages.sprwdq recoveredValue98 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprwdq)(recoveredValue97));
                     return;
                  }
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue107 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue107;
                  } else {
                     java.lang.String recoveredValue108 = "READ";
                     int recoveredValue109 = ((java.lang.String)(recoveredValue108)).length();
                     if (recoveredValue1 != recoveredValue109) {
                        java.io.IOException recoveredValue118 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue118;
                     } else {
                        java.lang.String recoveredValue119 = "READ";
                        boolean recoveredValue120 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue119));
                        if (!((recoveredValue120 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue129 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue129;
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue130 = "CLEAN";
            int recoveredValue131 = ((java.lang.String)(recoveredValue130)).length();
            if (recoveredValue1 != recoveredValue131) {
               if (recoveredValue14 != -1) {
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue140 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue140;
                  } else {
                     java.lang.String recoveredValue141 = "READ";
                     int recoveredValue142 = ((java.lang.String)(recoveredValue141)).length();
                     if (recoveredValue1 != recoveredValue142) {
                        java.io.IOException recoveredValue151 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue151;
                     } else {
                        java.lang.String recoveredValue152 = "READ";
                        boolean recoveredValue153 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue152));
                        if (!((recoveredValue153 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue162 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue162;
                     }
                  }
               } else {
                  java.lang.String recoveredValue163 = "DIRTY";
                  int recoveredValue164 = ((java.lang.String)(recoveredValue163)).length();
                  if (recoveredValue1 != recoveredValue164) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue173 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue173;
                     } else {
                        java.lang.String recoveredValue174 = "READ";
                        int recoveredValue175 = ((java.lang.String)(recoveredValue174)).length();
                        if (recoveredValue1 != recoveredValue175) {
                           java.io.IOException recoveredValue184 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue184;
                        } else {
                           java.lang.String recoveredValue185 = "READ";
                           boolean recoveredValue186 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue185));
                           if (!((recoveredValue186 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue195 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue195;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue196 = "DIRTY";
                     boolean recoveredValue197 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue196));
                     if (!((recoveredValue197 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwdq recoveredValue199 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprccq)(null));
                        com.spire.presentation.packages.sprwdq recoveredValue200 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprwdq)(recoveredValue199));
                        return;
                     }
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue209 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue209;
                     } else {
                        java.lang.String recoveredValue210 = "READ";
                        int recoveredValue211 = ((java.lang.String)(recoveredValue210)).length();
                        if (recoveredValue1 != recoveredValue211) {
                           java.io.IOException recoveredValue220 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue220;
                        } else {
                           java.lang.String recoveredValue221 = "READ";
                           boolean recoveredValue222 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue221));
                           if (!((recoveredValue222 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue231 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue231;
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue232 = "CLEAN";
               boolean recoveredValue233 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue232));
               if (!((recoveredValue233 ? 1 : 0) == 0)) {
                  int recoveredValue234 = (recoveredValue14 + 1);
                  java.lang.String recoveredValue235 = ((java.lang.String)(arg0)).substring((int)(recoveredValue234));
                  java.lang.String recoveredValue236 = " ";
                  java.lang.String[] recoveredValue237 = ((java.lang.String)(recoveredValue235)).split((java.lang.String)(recoveredValue236));
                  java.lang.String[] recoveredValue238 = recoveredValue237;
                  boolean recoveredValue239 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprwdq recoveredValue240 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprwdq)(null));
                  com.spire.presentation.packages.sprjzp.spr_u250A__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (java.lang.String[])(recoveredValue238));
                  return;
               }
               if (recoveredValue14 != -1) {
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue249 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue249;
                  } else {
                     java.lang.String recoveredValue250 = "READ";
                     int recoveredValue251 = ((java.lang.String)(recoveredValue250)).length();
                     if (recoveredValue1 != recoveredValue251) {
                        java.io.IOException recoveredValue260 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue260;
                     } else {
                        java.lang.String recoveredValue261 = "READ";
                        boolean recoveredValue262 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue261));
                        if (!((recoveredValue262 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue271 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue271;
                     }
                  }
               } else {
                  java.lang.String recoveredValue272 = "DIRTY";
                  int recoveredValue273 = ((java.lang.String)(recoveredValue272)).length();
                  if (recoveredValue1 != recoveredValue273) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue282 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue282;
                     } else {
                        java.lang.String recoveredValue283 = "READ";
                        int recoveredValue284 = ((java.lang.String)(recoveredValue283)).length();
                        if (recoveredValue1 != recoveredValue284) {
                           java.io.IOException recoveredValue293 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue293;
                        } else {
                           java.lang.String recoveredValue294 = "READ";
                           boolean recoveredValue295 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue294));
                           if (!((recoveredValue295 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue304 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue304;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue305 = "DIRTY";
                     boolean recoveredValue306 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue305));
                     if (!((recoveredValue306 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwdq recoveredValue308 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprccq)(null));
                        com.spire.presentation.packages.sprwdq recoveredValue309 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue29), (com.spire.presentation.packages.sprwdq)(recoveredValue308));
                        return;
                     }
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue318 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue318;
                     } else {
                        java.lang.String recoveredValue319 = "READ";
                        int recoveredValue320 = ((java.lang.String)(recoveredValue319)).length();
                        if (recoveredValue1 != recoveredValue320) {
                           java.io.IOException recoveredValue329 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue329;
                        } else {
                           java.lang.String recoveredValue330 = "READ";
                           boolean recoveredValue331 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue330));
                           if (!((recoveredValue331 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue340 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue340;
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue341 = ((java.lang.String)(arg0)).substring((int)(recoveredValue12));
         java.lang.String recoveredValue342 = recoveredValue341;
         java.lang.String recoveredValue343 = "REMOVE";
         int recoveredValue344 = ((java.lang.String)(recoveredValue343)).length();
         if (recoveredValue1 != recoveredValue344) {
            java.util.LinkedHashMap recoveredValue345 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
            java.lang.Object recoveredValue346 = ((java.util.LinkedHashMap)(recoveredValue345)).get((java.lang.Object)(recoveredValue342));
            com.spire.presentation.packages.sprjzp recoveredValue347 = (com.spire.presentation.packages.sprjzp)((java.lang.Object)(recoveredValue346));
            com.spire.presentation.packages.sprjzp recoveredValue348 = recoveredValue347;
            com.spire.presentation.packages.sprjzp recoveredValue357;
            joinrecoveredValue349: {
      if (recoveredValue347 != null) {
               recoveredValue357 = (com.spire.presentation.packages.sprjzp)(recoveredValue348);
               break joinrecoveredValue349;
            } else {
               com.spire.presentation.packages.sprjzp recoveredValue352 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(recoveredValue342), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprjzp recoveredValue353 = recoveredValue352;
               java.util.LinkedHashMap recoveredValue354 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
               java.lang.Object recoveredValue355 = ((java.util.LinkedHashMap)(recoveredValue354)).put((java.lang.Object)(recoveredValue342), (java.lang.Object)(recoveredValue353));
               recoveredValue357 = (com.spire.presentation.packages.sprjzp)(recoveredValue353);
               break joinrecoveredValue349;
            }
            }
            if (recoveredValue14 == -1) {
               if (recoveredValue14 != -1) {
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue366 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue366;
                  } else {
                     java.lang.String recoveredValue367 = "READ";
                     int recoveredValue368 = ((java.lang.String)(recoveredValue367)).length();
                     if (recoveredValue1 != recoveredValue368) {
                        java.io.IOException recoveredValue377 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue377;
                     } else {
                        java.lang.String recoveredValue378 = "READ";
                        boolean recoveredValue379 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue378));
                        if (!((recoveredValue379 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue388 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue388;
                     }
                  }
               } else {
                  java.lang.String recoveredValue389 = "DIRTY";
                  int recoveredValue390 = ((java.lang.String)(recoveredValue389)).length();
                  if (recoveredValue1 != recoveredValue390) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue399 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue399;
                     } else {
                        java.lang.String recoveredValue400 = "READ";
                        int recoveredValue401 = ((java.lang.String)(recoveredValue400)).length();
                        if (recoveredValue1 != recoveredValue401) {
                           java.io.IOException recoveredValue410 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue410;
                        } else {
                           java.lang.String recoveredValue411 = "READ";
                           boolean recoveredValue412 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue411));
                           if (!((recoveredValue412 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue421 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue421;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue422 = "DIRTY";
                     boolean recoveredValue423 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue422));
                     if (!((recoveredValue423 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwdq recoveredValue425 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprccq)(null));
                        com.spire.presentation.packages.sprwdq recoveredValue426 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprwdq)(recoveredValue425));
                        return;
                     }
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue435 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue435;
                     } else {
                        java.lang.String recoveredValue436 = "READ";
                        int recoveredValue437 = ((java.lang.String)(recoveredValue436)).length();
                        if (recoveredValue1 != recoveredValue437) {
                           java.io.IOException recoveredValue446 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue446;
                        } else {
                           java.lang.String recoveredValue447 = "READ";
                           boolean recoveredValue448 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue447));
                           if (!((recoveredValue448 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue457 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue457;
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue458 = "CLEAN";
               int recoveredValue459 = ((java.lang.String)(recoveredValue458)).length();
               if (recoveredValue1 != recoveredValue459) {
                  if (recoveredValue14 != -1) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue468 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue468;
                     } else {
                        java.lang.String recoveredValue469 = "READ";
                        int recoveredValue470 = ((java.lang.String)(recoveredValue469)).length();
                        if (recoveredValue1 != recoveredValue470) {
                           java.io.IOException recoveredValue479 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue479;
                        } else {
                           java.lang.String recoveredValue480 = "READ";
                           boolean recoveredValue481 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue480));
                           if (!((recoveredValue481 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue490 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue490;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue491 = "DIRTY";
                     int recoveredValue492 = ((java.lang.String)(recoveredValue491)).length();
                     if (recoveredValue1 != recoveredValue492) {
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue501 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue501;
                        } else {
                           java.lang.String recoveredValue502 = "READ";
                           int recoveredValue503 = ((java.lang.String)(recoveredValue502)).length();
                           if (recoveredValue1 != recoveredValue503) {
                              java.io.IOException recoveredValue512 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue512;
                           } else {
                              java.lang.String recoveredValue513 = "READ";
                              boolean recoveredValue514 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue513));
                              if (!((recoveredValue514 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue523 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue523;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue524 = "DIRTY";
                        boolean recoveredValue525 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue524));
                        if (!((recoveredValue525 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprwdq recoveredValue527 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprccq)(null));
                           com.spire.presentation.packages.sprwdq recoveredValue528 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprwdq)(recoveredValue527));
                           return;
                        }
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue537 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue537;
                        } else {
                           java.lang.String recoveredValue538 = "READ";
                           int recoveredValue539 = ((java.lang.String)(recoveredValue538)).length();
                           if (recoveredValue1 != recoveredValue539) {
                              java.io.IOException recoveredValue548 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue548;
                           } else {
                              java.lang.String recoveredValue549 = "READ";
                              boolean recoveredValue550 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue549));
                              if (!((recoveredValue550 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue559 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue559;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue560 = "CLEAN";
                  boolean recoveredValue561 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue560));
                  if (!((recoveredValue561 ? 1 : 0) == 0)) {
                     int recoveredValue562 = (recoveredValue14 + 1);
                     java.lang.String recoveredValue563 = ((java.lang.String)(arg0)).substring((int)(recoveredValue562));
                     java.lang.String recoveredValue564 = " ";
                     java.lang.String[] recoveredValue565 = ((java.lang.String)(recoveredValue563)).split((java.lang.String)(recoveredValue564));
                     java.lang.String[] recoveredValue566 = recoveredValue565;
                     boolean recoveredValue567 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprwdq recoveredValue568 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprwdq)(null));
                     com.spire.presentation.packages.sprjzp.spr_u250A__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (java.lang.String[])(recoveredValue566));
                     return;
                  }
                  if (recoveredValue14 != -1) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue577 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue577;
                     } else {
                        java.lang.String recoveredValue578 = "READ";
                        int recoveredValue579 = ((java.lang.String)(recoveredValue578)).length();
                        if (recoveredValue1 != recoveredValue579) {
                           java.io.IOException recoveredValue588 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue588;
                        } else {
                           java.lang.String recoveredValue589 = "READ";
                           boolean recoveredValue590 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue589));
                           if (!((recoveredValue590 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue599 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue599;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue600 = "DIRTY";
                     int recoveredValue601 = ((java.lang.String)(recoveredValue600)).length();
                     if (recoveredValue1 != recoveredValue601) {
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue610 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue610;
                        } else {
                           java.lang.String recoveredValue611 = "READ";
                           int recoveredValue612 = ((java.lang.String)(recoveredValue611)).length();
                           if (recoveredValue1 != recoveredValue612) {
                              java.io.IOException recoveredValue621 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue621;
                           } else {
                              java.lang.String recoveredValue622 = "READ";
                              boolean recoveredValue623 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue622));
                              if (!((recoveredValue623 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue632 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue632;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue633 = "DIRTY";
                        boolean recoveredValue634 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue633));
                        if (!((recoveredValue634 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprwdq recoveredValue636 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprccq)(null));
                           com.spire.presentation.packages.sprwdq recoveredValue637 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue357), (com.spire.presentation.packages.sprwdq)(recoveredValue636));
                           return;
                        }
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue646 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue646;
                        } else {
                           java.lang.String recoveredValue647 = "READ";
                           int recoveredValue648 = ((java.lang.String)(recoveredValue647)).length();
                           if (recoveredValue1 != recoveredValue648) {
                              java.io.IOException recoveredValue657 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue657;
                           } else {
                              java.lang.String recoveredValue658 = "READ";
                              boolean recoveredValue659 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue658));
                              if (!((recoveredValue659 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue668 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue668;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue669 = "REMOVE";
            boolean recoveredValue670 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue669));
            if (!((recoveredValue670 ? 1 : 0) == 0)) {
               java.util.LinkedHashMap recoveredValue671 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
               java.lang.Object recoveredValue672 = ((java.util.LinkedHashMap)(recoveredValue671)).remove((java.lang.Object)(recoveredValue342));
               return;
            }
            java.util.LinkedHashMap recoveredValue673 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
            java.lang.Object recoveredValue674 = ((java.util.LinkedHashMap)(recoveredValue673)).get((java.lang.Object)(recoveredValue342));
            com.spire.presentation.packages.sprjzp recoveredValue675 = (com.spire.presentation.packages.sprjzp)((java.lang.Object)(recoveredValue674));
            com.spire.presentation.packages.sprjzp recoveredValue676 = recoveredValue675;
            com.spire.presentation.packages.sprjzp recoveredValue685;
            joinrecoveredValue677: {
      if (recoveredValue675 != null) {
               recoveredValue685 = (com.spire.presentation.packages.sprjzp)(recoveredValue676);
               break joinrecoveredValue677;
            } else {
               com.spire.presentation.packages.sprjzp recoveredValue680 = new com.spire.presentation.packages.sprjzp((com.spire.presentation.packages.sprfaq)(this), (java.lang.String)(recoveredValue342), (com.spire.presentation.packages.sprccq)(null));
               com.spire.presentation.packages.sprjzp recoveredValue681 = recoveredValue680;
               java.util.LinkedHashMap recoveredValue682 = ((com.spire.presentation.packages.sprfaq)(this)).spr_u00AC_;
               java.lang.Object recoveredValue683 = ((java.util.LinkedHashMap)(recoveredValue682)).put((java.lang.Object)(recoveredValue342), (java.lang.Object)(recoveredValue681));
               recoveredValue685 = (com.spire.presentation.packages.sprjzp)(recoveredValue681);
               break joinrecoveredValue677;
            }
            }
            if (recoveredValue14 == -1) {
               if (recoveredValue14 != -1) {
                  if (recoveredValue14 != -1) {
                     java.io.IOException recoveredValue694 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue694;
                  } else {
                     java.lang.String recoveredValue695 = "READ";
                     int recoveredValue696 = ((java.lang.String)(recoveredValue695)).length();
                     if (recoveredValue1 != recoveredValue696) {
                        java.io.IOException recoveredValue705 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue705;
                     } else {
                        java.lang.String recoveredValue706 = "READ";
                        boolean recoveredValue707 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue706));
                        if (!((recoveredValue707 ? 1 : 0) == 0)) {
                           return;
                        }
                        java.io.IOException recoveredValue716 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue716;
                     }
                  }
               } else {
                  java.lang.String recoveredValue717 = "DIRTY";
                  int recoveredValue718 = ((java.lang.String)(recoveredValue717)).length();
                  if (recoveredValue1 != recoveredValue718) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue727 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue727;
                     } else {
                        java.lang.String recoveredValue728 = "READ";
                        int recoveredValue729 = ((java.lang.String)(recoveredValue728)).length();
                        if (recoveredValue1 != recoveredValue729) {
                           java.io.IOException recoveredValue738 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue738;
                        } else {
                           java.lang.String recoveredValue739 = "READ";
                           boolean recoveredValue740 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue739));
                           if (!((recoveredValue740 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue749 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue749;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue750 = "DIRTY";
                     boolean recoveredValue751 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue750));
                     if (!((recoveredValue751 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprwdq recoveredValue753 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprccq)(null));
                        com.spire.presentation.packages.sprwdq recoveredValue754 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprwdq)(recoveredValue753));
                        return;
                     }
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue763 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue763;
                     } else {
                        java.lang.String recoveredValue764 = "READ";
                        int recoveredValue765 = ((java.lang.String)(recoveredValue764)).length();
                        if (recoveredValue1 != recoveredValue765) {
                           java.io.IOException recoveredValue774 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue774;
                        } else {
                           java.lang.String recoveredValue775 = "READ";
                           boolean recoveredValue776 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue775));
                           if (!((recoveredValue776 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue785 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue785;
                        }
                     }
                  }
               }
            } else {
               java.lang.String recoveredValue786 = "CLEAN";
               int recoveredValue787 = ((java.lang.String)(recoveredValue786)).length();
               if (recoveredValue1 != recoveredValue787) {
                  if (recoveredValue14 != -1) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue796 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue796;
                     } else {
                        java.lang.String recoveredValue797 = "READ";
                        int recoveredValue798 = ((java.lang.String)(recoveredValue797)).length();
                        if (recoveredValue1 != recoveredValue798) {
                           java.io.IOException recoveredValue807 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue807;
                        } else {
                           java.lang.String recoveredValue808 = "READ";
                           boolean recoveredValue809 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue808));
                           if (!((recoveredValue809 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue818 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue818;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue819 = "DIRTY";
                     int recoveredValue820 = ((java.lang.String)(recoveredValue819)).length();
                     if (recoveredValue1 != recoveredValue820) {
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue829 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue829;
                        } else {
                           java.lang.String recoveredValue830 = "READ";
                           int recoveredValue831 = ((java.lang.String)(recoveredValue830)).length();
                           if (recoveredValue1 != recoveredValue831) {
                              java.io.IOException recoveredValue840 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue840;
                           } else {
                              java.lang.String recoveredValue841 = "READ";
                              boolean recoveredValue842 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue841));
                              if (!((recoveredValue842 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue851 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue851;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue852 = "DIRTY";
                        boolean recoveredValue853 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue852));
                        if (!((recoveredValue853 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprwdq recoveredValue855 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprccq)(null));
                           com.spire.presentation.packages.sprwdq recoveredValue856 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprwdq)(recoveredValue855));
                           return;
                        }
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue865 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue865;
                        } else {
                           java.lang.String recoveredValue866 = "READ";
                           int recoveredValue867 = ((java.lang.String)(recoveredValue866)).length();
                           if (recoveredValue1 != recoveredValue867) {
                              java.io.IOException recoveredValue876 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue876;
                           } else {
                              java.lang.String recoveredValue877 = "READ";
                              boolean recoveredValue878 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue877));
                              if (!((recoveredValue878 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue887 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue887;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue888 = "CLEAN";
                  boolean recoveredValue889 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue888));
                  if (!((recoveredValue889 ? 1 : 0) == 0)) {
                     int recoveredValue890 = (recoveredValue14 + 1);
                     java.lang.String recoveredValue891 = ((java.lang.String)(arg0)).substring((int)(recoveredValue890));
                     java.lang.String recoveredValue892 = " ";
                     java.lang.String[] recoveredValue893 = ((java.lang.String)(recoveredValue891)).split((java.lang.String)(recoveredValue892));
                     java.lang.String[] recoveredValue894 = recoveredValue893;
                     boolean recoveredValue895 = com.spire.presentation.packages.sprjzp.spr_u233E__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprwdq recoveredValue896 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprwdq)(null));
                     com.spire.presentation.packages.sprjzp.spr_u250A__u2534_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (java.lang.String[])(recoveredValue894));
                     return;
                  }
                  if (recoveredValue14 != -1) {
                     if (recoveredValue14 != -1) {
                        java.io.IOException recoveredValue905 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue905;
                     } else {
                        java.lang.String recoveredValue906 = "READ";
                        int recoveredValue907 = ((java.lang.String)(recoveredValue906)).length();
                        if (recoveredValue1 != recoveredValue907) {
                           java.io.IOException recoveredValue916 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue916;
                        } else {
                           java.lang.String recoveredValue917 = "READ";
                           boolean recoveredValue918 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue917));
                           if (!((recoveredValue918 ? 1 : 0) == 0)) {
                              return;
                           }
                           java.io.IOException recoveredValue927 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue927;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue928 = "DIRTY";
                     int recoveredValue929 = ((java.lang.String)(recoveredValue928)).length();
                     if (recoveredValue1 != recoveredValue929) {
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue938 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue938;
                        } else {
                           java.lang.String recoveredValue939 = "READ";
                           int recoveredValue940 = ((java.lang.String)(recoveredValue939)).length();
                           if (recoveredValue1 != recoveredValue940) {
                              java.io.IOException recoveredValue949 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue949;
                           } else {
                              java.lang.String recoveredValue950 = "READ";
                              boolean recoveredValue951 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue950));
                              if (!((recoveredValue951 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue960 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue960;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue961 = "DIRTY";
                        boolean recoveredValue962 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue961));
                        if (!((recoveredValue962 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprwdq recoveredValue964 = new com.spire.presentation.packages.sprwdq((com.spire.presentation.packages.sprfaq)(this), (com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprccq)(null));
                           com.spire.presentation.packages.sprwdq recoveredValue965 = com.spire.presentation.packages.sprjzp.spr_u25D1__u2535_((com.spire.presentation.packages.sprjzp)(recoveredValue685), (com.spire.presentation.packages.sprwdq)(recoveredValue964));
                           return;
                        }
                        if (recoveredValue14 != -1) {
                           java.io.IOException recoveredValue974 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue974;
                        } else {
                           java.lang.String recoveredValue975 = "READ";
                           int recoveredValue976 = ((java.lang.String)(recoveredValue975)).length();
                           if (recoveredValue1 != recoveredValue976) {
                              java.io.IOException recoveredValue985 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue985;
                           } else {
                              java.lang.String recoveredValue986 = "READ";
                              boolean recoveredValue987 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue986));
                              if (!((recoveredValue987 ? 1 : 0) == 0)) {
                                 return;
                              }
                              java.io.IOException recoveredValue996 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxvh.spr_u2156__u201C_((java.lang.String)(("f~vhcupdvt3z|ea~r|3|z~v*3"))))))))).append((java.lang.String)(arg0))))).toString())));
                              throw recoveredValue996;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
