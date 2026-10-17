package com.spire.presentation.collections;

import com.spire.presentation.ICommentAuthor;
import com.spire.presentation.Presentation;
import com.spire.presentation.Shape;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjkca;
import com.spire.presentation.packages.sprkbb;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxno;
import com.spire.presentation.packages.spryfz;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class CommentAuthorList {
   private sprrbca spr_u2018_;
   public long spr_u2020_;
   public static final String spr_u2026_ = "/ppt/authors.xml";
   private spryfz spr_u203C_;
   public sprwvn spr_u201D_;
   public static final String spr_u2031_ = "/ppt/commentAuthors.xml";

   public CommentAuthorList(sprrbca sprrbca) {
      this.spr_u2018_ = sprrbca;
      this.spr_u201D_ = new sprwvn();
   }

   public ICommentAuthor addAuthor(String s, String s1) throws Exception {
      synchronized (this.spr_u201D_.getSyncRoot()) {
         long i = this.spr_u2020_++;
         ICommentAuthor icommentauthor = null;
         if (!this.spr_u2446__u3020_/* $VF was: spr⑆〠 */(s1)) {
            throw new Exception(
               sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "Z\u001aKRH\u001bK\u001eJRA\u0014\u000eUG\u001cG\u0006G\u0013B\u0001\tRC\u0007]\u0006\u000e\u0007@\u001b_\u0007K\\"
               )
            );
         }

         icommentauthor = new sprjkca(this.spr_u2018_, i, s, s1);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, icommentauthor);
         return icommentauthor;
      }
   }

   public ICommentAuthor[] toArray() {
      return (ICommentAuthor[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u201D_), ICommentAuthor.class);
   }

   public ICommentAuthor spr_u250D__u3004_/* $VF was: spr┍〄 */(long i) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         ICommentAuthor a;
         if ((a = (ICommentAuthor)iterator.next()).getId() == i) {
            return a;
         }
      }

      return null;
   }

   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws InvocationTargetException, InstantiationException, sprftaa, IllegalAccessException {
      for (Object __recoveredObject77 : this.spr_u201D_) { Shape shape = (Shape)__recoveredObject77;
         try {
            shape.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void spr_u2154__u2109_/* $VF was: spr⅔℉ */(sprkyq sprkyq) {
      this.spr_u203C_ = sprkyq.spr_u00AE_;
      this.spr_u203C_.spr_u201D_ = this;
      sprhfr sprhfr = null;
      Iterator iterator = sprkyq.spr_u252F__u253B_/* $VF was: spr┯┻ */().iterator();

      label30:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            sprhfr sprhfrx;
            if ((sprhfrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
               if ("cmAuthor".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  long ax;
                  if (((ax = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", 0L)) & 4294967295L) >= (this.spr_u2020_ & 4294967295L)) {
                     this.spr_u2020_ = (ax & 4294967295L) + 1L;
                  }

                  String axx = sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", "");
                  String axxx = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("initials", "", "");
                  int axxxx = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("lastIdx", "", 1);
                  int k = sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("clrIdx", "", 0);
                  sprjkca axxxxx = new sprjkca(this.spr_u2018_, ax, axx, axxx, axxxx, k);
                  axxxxx.spr_u00A9_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, axxxxx);
               } else if ("author".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  String s3 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("id", "", "");
                  String ax = sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", "");
                  String s4 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("initials", "", "");
                  String s5 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */(sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0012K\u0013g\u0005"), "", "");
                  String s6 = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0000A\u0004G\u0016K\u0000g\u0016"), "", "");
                  sprjkca sprjkca = new sprjkca(this.spr_u2018_, s3, ax, s4, s5, s6);
                  sprjkca.spr_u00A9_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
                  this.spr_u201D_.add(sprjkca);
               }
               continue label30;
            }
         }

         return;
      }
   }

   public void spr_u2580__u3020_/* $VF was: spr▀〠 */(sprqkz sprqkz, sprdpz sprdpz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.getCount() == 0) {
         sprqkz.spr_u2026_
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors");
      } else {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new spryfz("/ppt/commentAuthors.xml");
            this.spr_u203C_.spr_u201C_ = "application/vnd.openxmlformats-officedocument.presentationml.commentAuthors+xml";
            this.spr_u203C_.spr_u201D_ = this;
            this.spr_u203C_.spr_u00B6_ = new sprkez(sprqkz);
            this.spr_u203C_.spr_u00B6_.spr_u00AE_ = this.spr_u203C_;
            this.spr_u203C_
               .spr_u00B6_
               .spr_u224B__u253B_/* $VF was: spr≋┻ */(
                  sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "]\u0011\u0019C\r\u000e\u0017K\u0013]\bA\u000f\u0013C\u001fO\u001eC\u000e\u0004@\u0002A\u0005G\u000fI\\\f4z'\u0003Y\fA]\u0015O\u000fJ\u0000B\u000e@\u0004\u0013CW\u0004]C\u0011_\u0012\u0011\u0014\u0002C [\u0015F\u000e\\-]\u0015\u000e\u0019C\r@\u0012\u0014\u0000\u0013CF\u0015Z\u0011\u0014N\u0001\u0012M\tK\fO\u0012\u0000\u000e^\u0004@\u0019C\rH\u000e\\\fO\u0015]OA\u0013INJ\u0013O\u0016G\u000fI\fBN\u001cQ\u001eW\u0001\fO\b@C\u000e\u0019C\r@\u0012\u0014\u0013\u0013CF\u0015Z\u0011\u0014N\u0001\u0012M\tK\fO\u0012\u0000\u000e^\u0004@\u0019C\rH\u000e\\\fO\u0015]OA\u0013INA\u0007H\bM\u0004j\u000eM\u0014C\u0004@\u0015\u0001S\u001eQ\u0018N\\\u0004B\u0000Z\bA\u000f]\tG\u0011]C\u000e\u0019C\r@\u0012\u0014\u0011\u0013CF\u0015Z\u0011\u0014N\u0001\u0012M\tK\fO\u0012\u0000\u000e^\u0004@\u0019C\rH\u000e\\\fO\u0015]OA\u0013IN^\u0013K\u0012K\u000fZ\u0000Z\bA\u000fC\r\u0001S\u001eQ\u0018NC\u0000G\u000f\fA\u0001_"
                  )
               );
            sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(this.spr_u203C_);
         }

         sprhfr a;
         sprhfr sprhfrx = a = this.spr_u203C_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */();
         String ax = sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         sprhfrx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         int i = 0;
         boolean axx = true;
         Iterator iterator = ((Iterable)this).iterator();

         while (iterator.hasNext()) {
            ICommentAuthor axxx;
            if ((axxx = (ICommentAuthor)iterator.next()) instanceof sprjkca && ((sprjkca)axxx).spr_u2020_) {
               if (axx) {
                  sprqkz.spr_u2447__u2591_/* $VF was: spr⑇░ */(this.spr_u203C_.spr_u2018_);
                  this.spr_u203C_.spr_u2018_ = "/ppt/authors.xml";
                  this.spr_u203C_.spr_u201C_ = "application/vnd.ms-powerpoint.authors+xml";
                  this.spr_u203C_.spr_u00B6_.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
                  this.spr_u203C_
                     .spr_u00B6_
                     .spr_u224B__u253B_/* $VF was: spr≋┻ */(
                        sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0012MV\u001fBRX\u0017\\\u0001G\u001d@O\fC\u0000B\fRK\u001cM\u001dJ\u001b@\u0015\u0013P{&h_\u0016P\u000e\u0001Z\u0013@\u0016O\u001eA\u001cKO\f\u000bK\u0001\fM\u0010N^C\u0016J\u0014\u0013[\u0006F\u001d\\>]\u0006\u000e\nC\u001e@\u0001\u0014\u0013\u0013PF\u0006Z\u0002\u0014]\u0001\u0001M\u001aK\u001fO\u0001\u0000\u001d^\u0017@\nC\u001eH\u001d\\\u001fO\u0006]\\A\u0000I]J\u0000O\u0005G\u001cI\u001fB]\u001cB\u001eD\u0001\u001fO\u001b@P\u000e\nC\u001e@\u0001\u0014\u0000\u0013PF\u0006Z\u0002\u0014]\u0001\u0001M\u001aK\u001fO\u0001\u0000\u001d^\u0017@\nC\u001eH\u001d\\\u001fO\u0006]\\A\u0000I]A\u0014H\u001bM\u0017j\u001dM\u0007C\u0017@\u0006\u0001@\u001eB\u0018]\\\u0017B\u0013Z\u001bA\u001c]\u001aG\u0002]P\u000e\nC\u001e@\u0001\u0014\u0002\u001fJ\u0016O\f\u001aZ\u0006^H\u0001]]\u0011F\u0017C\u0013]\\C\u001bM\u0000A\u0001A\u0014Z\\M\u001dC]A\u0014H\u001bM\u0017\u0001\u0002A\u0005K\u0000^\u001dG\u001cZ]\u001cB\u001fJ\u0001J\u0001\u001fO\u001b@P\u0001L"
                        )
                     );
                  sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(this.spr_u203C_);
               }

               sprjkca sprjkca = (sprjkca)axxx;
               sprhfr sprhfrxx = this.spr_u203C_
                  .spr_u00B6_
                  .spr_u252F__u253B_/* $VF was: spr┯┻ */()
                  .spr_u25A1__u253B_/* $VF was: spr□┻ */("author", this.spr_u203C_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25A0__u250E_/* $VF was: spr■┎ */());
               sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("id", "", sprjkca.spr_u2019_);
               sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("name", "", sprjkca.getName());
               sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("initials", "", sprjkca.getInitials());
               sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0012K\u0013g\u0005"), "", sprjkca.spr_u2018_);
               sprhfrxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0000A\u0004G\u0016K\u0000g\u0016"), "", sprjkca.spr_u203C_);
               axxx.getExtensionList().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx);
               if (axx) {
                  spredz[] aspredz1;
                  if ((aspredz1 = sprqkz.spr_u2026_.spr_u2022_.spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.microsoft.com/office/2018/10/relationships/authors")).length == 0) {
                     sprqkz.spr_u2026_.spr_u2022_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.microsoft.com/office/2018/10/relationships/authors", this.spr_u203C_.spr_u2018_);
                  } else {
                     aspredz1[0].spr_u2326__u2542_/* $VF was: spr⌦╂ */(this.spr_u203C_.spr_u2018_);
                  }

                  axx = false;
               }
            } else {
               sprhfr axxxx;
               sprhfr sprhfrxxx = axxxx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("cmAuthor", ax);
               axxx.getCommentsList().spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
               axxxx.spr_u257C__u253A_/* $VF was: spr╼┺ */("id", "", axxx.getId());
               axxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("name", "", axxx.getName());
               sprhfrxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("initials", "", axxx.getInitials());
               sprhfrxxx.spr_u3027__u253B_/* $VF was: spr〧┻ */("lastIdx", "", axxx.getLastIndex());
               int axxxxx;
               if ((axxxxx = axxx.getColorIndex()) < 0) {
                  axxxxx = i + 1;
               }

               if (axxxxx > i) {
                  i = axxxxx;
               }

               axxxx.spr_u3027__u253B_/* $VF was: spr〧┻ */("clrIdx", "", axxxxx);
               axxx.getExtensionList().spr_u2021__u2539_/* $VF was: spr‡┹ */(axxxx);
               if (axx) {
                  spredz[] axxxxxx;
                  if ((
                        axxxxxx = sprqkz.spr_u2026_
                           .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                           .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors")
                     ).length
                     == 0) {
                     sprqkz.spr_u2026_
                        .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                        .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors", this.spr_u203C_.spr_u2018_);
                  } else {
                     axxxxxx[0].spr_u2326__u2542_/* $VF was: spr⌦╂ */(this.spr_u203C_.spr_u2018_);
                  }

                  axx = false;
               }
            }
         }
      }
   }

   public ICommentAuthor[] findByNameAndInitials(String s, String s1) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         ICommentAuthor a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (ICommentAuthor)iterator.next()).getName(), s)
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.getInitials(), s1)) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return (ICommentAuthor[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), ICommentAuthor.class);
   }

   public ICommentAuthor spr_u2509__u2516_/* $VF was: spr┉┖ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         ICommentAuthor ax;
         sprjkca axx;
         if ((ax = (ICommentAuthor)this.spr_u201D_.get(a)) instanceof sprjkca && (axx = (sprjkca)ax).spr_u2019_ != null && axx.spr_u2019_.equals(s)) {
            return ax;
         }
      }

      return null;
   }

   public ICommentAuthor[] findByName(String s) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         ICommentAuthor a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (ICommentAuthor)iterator.next()).getName(), s)) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         }
      }

      return (ICommentAuthor[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(arraylist, ICommentAuthor.class);
   }

   public ICommentAuthor get(int i) {
      return (ICommentAuthor)this.spr_u201D_.get(i);
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public sprtca iterator() {
      return this.spr_u201D_.iterator();
   }

   public void spr_u3180__u3020_/* $VF was: sprㆀ〠 */(sprqkz sprqkz, sprdpz sprdpz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.getCount() == 0) {
         sprqkz.spr_u2026_
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/commentAuthors");
      } else {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new spryfz("/ppt/authors.xml");
            this.spr_u203C_.spr_u201C_ = "application/vnd.ms-powerpoint.authors+xml";
            this.spr_u203C_.spr_u201D_ = this;
            this.spr_u203C_.spr_u00B6_ = new sprkez(sprqkz);
            this.spr_u203C_.spr_u00B6_.spr_u00AE_ = this.spr_u203C_;
            this.spr_u203C_
               .spr_u00B6_
               .spr_u224B__u253B_/* $VF was: spr≋┻ */(
                  sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "]\u0011\u0019C\r\u000e\u0017K\u0013]\bA\u000f\u0013C\u001fO\u001eC\u000e\u0004@\u0002A\u0005G\u000fI\\\f4z'\u0003Y\fA]\u0015O\u000fJ\u0000B\u000e@\u0004\u0013CW\u0004]C\u0011_$]^P\u0016Y\u0014\u0000[\u0015F\u000e\\-]\u0015\u000e\u0019C\r@\u0012\u0014\u0000\u0013CF\u0015Z\u0011\u0014N\u0001\u0012M\tK\fO\u0012\u0000\u000e^\u0004@\u0019C\rH\u000e\\\fO\u0015]OA\u0013INJ\u0013O\u0016G\u000fI\fBN\u001cQ\u001eW\u0001\fO\b@C\u000e\u0019C\r@\u0012\u0014\u0013\u0013CF\u0015Z\u0011\u0014N\u0001\u0012M\tK\fO\u0012\u0000\u000e^\u0004@\u0019C\rH\u000e\\\fO\u0015]OA\u0013INA\u0007H\bM\u0004j\u000eM\u0014C\u0004@\u0015\u0001S\u001eQ\u0018N\\\u0004B\u0000Z\bA\u000f]\tG\u0011]C\u000e\u0019C\r@\u0012\u0014\u0011\u001fY\u0016\\\f\tZ\u0015^[\u0001N]\u0002F\u0004C\u0000]OC\bM\u0013A\u0012A\u0007ZOM\u000eCNA\u0007H\bM\u0004\u0001\u0011A\u0016K\u0013^\u000eG\u000fZN\u001cQ\u001fY\u0001Y\u0001\fO\b@C\u0001_"
                  )
               );
            sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(this.spr_u203C_);
         }

         sprhfr a;
         sprhfr sprhfrx = a = this.spr_u203C_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */();
         String ax = sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         sprhfrx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         Iterator iterator = ((Iterable)this).iterator();

         while (iterator.hasNext()) {
            ICommentAuthor axx;
            if ((axx = (ICommentAuthor)iterator.next()) instanceof sprjkca && ((sprjkca)axx).spr_u2020_) {
               sprjkca sprjkca = (sprjkca)axx;
               sprhfr axxx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("author", "http://schemas.microsoft.com/office/powerpoint/2018/8/main");
               axxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("id", "", sprjkca.spr_u2019_);
               axxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("name", "", sprjkca.getName());
               axxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("initials", "", sprjkca.getInitials());
               axxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(sprkbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0001K\u0000g\u0016"), "", sprjkca.spr_u2018_);
               axxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0013A\u0017G\u0005K\u0013g\u0005"), "", sprjkca.spr_u203C_);
               axx.getExtensionList().spr_u2021__u2539_/* $VF was: spr‡┹ */(axxx);
            }
         }

         spredz[] aspredz;
         if ((
               aspredz = sprqkz.spr_u2026_
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.microsoft.com/office/2018/10/relationships/authors")
            ).length
            == 0) {
            sprqkz.spr_u2026_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.microsoft.com/office/2018/10/relationships/authors", this.spr_u203C_.spr_u2018_);
         } else {
            aspredz[0].spr_u2326__u2542_/* $VF was: spr⌦╂ */(this.spr_u203C_.spr_u2018_);
         }
      }
   }

   public Presentation getPresentation() {
      return new Presentation(this.spr_u2018_);
   }

   private boolean spr_u2446__u3020_(java.lang.String arg0) {
      int recoveredValue0 = 1;
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.collections.CommentAuthorList)(this)).spr_u201D_;
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return ((recoveredValue4 & 1) != 0);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.ICommentAuthor recoveredValue8 = (com.spire.presentation.ICommentAuthor)(recoveredValue7);
            java.lang.String recoveredValue9 = ((com.spire.presentation.ICommentAuthor)(recoveredValue8)).getInitials();
            boolean recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue9), (java.lang.String)(arg0));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               int recoveredValue11 = (int)(recoveredValue4);
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               int recoveredValue12 = 0;
               return ((0 & 1) != 0);
            }
         }
      }
   }
}
