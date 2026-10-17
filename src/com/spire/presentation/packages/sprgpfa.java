package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.MediaSizeName;

public class sprgpfa {
   private static Map<MediaSizeName, sprbjq> spr_u201D_ = new HashMap<>();
   private static Map<String, MediaSize> spr_u2031_ = new HashMap<>();

   public static sprbjq spr_u2121__u201C__uFEFF__u2014_/* $VF was: spr℡“﻿— */(MediaSizeName mediasizename) {
      return spr_u201D_.get(mediasizename);
   }

   public static MediaSize spr_u25CD__u201D__uFEFF__u2014_/* $VF was: spr◍”﻿— */(String s) {
      return spr_u2031_.get(s);
   }

   static {
      MediaSize mediasize;
      MediaSize mediasize1 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_A2);
      int i = (int)mediasize1.getX(25400) * 100;
      int j = (int)mediasize1.getY(25400) * 100;
      String s = sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("&/");
      spr_u201D_.put(MediaSizeName.ISO_A2, new sprbjq(s, i, j, 66, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize2 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_A3);
      i = (int)(mediasize2.getX(25400) * 100.0F);
      j = (int)(mediasize2.getY(25400) * 100.0F);
      s = "A3";
      spr_u201D_.put(MediaSizeName.ISO_A3, new sprbjq(s, i, j, 8, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize3 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_A4);
      i = (int)mediasize3.getX(25400) * 100;
      j = (int)mediasize3.getY(25400) * 100;
      s = "A4";
      spr_u201D_.put(MediaSizeName.ISO_A4, new sprbjq("A4", i, j, 9, true));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize4 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_A5);
      i = (int)mediasize4.getX(25400) * 100;
      j = (int)mediasize4.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("kG");
      spr_u201D_.put(MediaSizeName.ISO_A5, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("&("), i, j, 11, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize5 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_A6);
      i = (int)mediasize5.getX(25400) * 100;
      j = (int)mediasize5.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("kD");
      spr_u201D_.put(MediaSizeName.ISO_A6, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("&+"), i, j, 70, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize6 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_B4);
      i = (int)mediasize6.getX(25400) * 100;
      j = (int)mediasize6.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("hF");
      spr_u201D_.put(MediaSizeName.ISO_B4, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("%)"), i, j, 12, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize7 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_B5);
      i = (int)mediasize7.getX(25400) * 100;
      j = (int)mediasize7.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("hG");
      spr_u201D_.put(MediaSizeName.ISO_B5, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("%("), i, j, 13, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize8 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_B6);
      i = (int)mediasize8.getX(25400) * 100;
      j = (int)mediasize8.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("hDo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ISO_B6, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("%+\"s\u0011x\u000br\u0017x"), i, j, 35, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize9 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_C3);
      i = (int)mediasize9.getX(25400) * 100;
      j = (int)mediasize9.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("iAo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ISO_C3, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("$.\"s\u0011x\u000br\u0017x"), i, j, 29, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize10 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_C4);
      i = (int)mediasize10.getX(25400) * 100;
      j = (int)mediasize10.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("iFo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ISO_C4, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("$)\"s\u0011x\u000br\u0017x"), i, j, 30, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize11 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_C5);
      i = (int)mediasize11.getX(25400) * 100;
      j = (int)mediasize11.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("iGo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ISO_C5, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("$(\"s\u0011x\u000br\u0017x"), i, j, 28, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize12 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ISO_C6);
      i = (int)mediasize12.getX(25400) * 100;
      j = (int)mediasize12.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("iDo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ISO_C6, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("$(\"s\u0011x\u000br\u0017x"), i, j, 31, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize13 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.C);
      i = (int)mediasize13.getX(25400) * 100;
      j = (int)mediasize13.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("i!B\u0017O\u0006");
      spr_u201D_.put(MediaSizeName.C, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("$N\u000fx\u0002i"), i, j, 24, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize14 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.D);
      i = (int)mediasize14.getX(25400) * 100;
      j = (int)mediasize14.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("n!B\u0017O\u0006");
      spr_u201D_.put(MediaSizeName.C, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("#N\u000fx\u0002i"), i, j, 25, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize15 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.E);
      i = (int)mediasize15.getX(25400) * 100;
      j = (int)mediasize15.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("o!B\u0017O\u0006");
      spr_u201D_.put(MediaSizeName.E, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"N\u000fx\u0002i"), i, j, 26, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize16 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.EXECUTIVE);
      i = (int)mediasize16.getX(25400) * 100;
      j = (int)mediasize16.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("7R\u0017I\u0007^\u001b\\\u0017");
      spr_u201D_.put(MediaSizeName.EXECUTIVE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u001fx\u0004h\u0013t\u0011x"), i, j, 7, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize17 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.FOLIO);
      i = (int)mediasize17.getX(25400) * 100;
      j = (int)mediasize17.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("4E\u001eC\u001d");
      spr_u201D_.put(MediaSizeName.FOLIO, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\bq\u000er"), i, j, 14, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize18 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.ITALY_ENVELOPE);
      i = (int)mediasize18.getX(25400) * 100;
      j = (int)mediasize18.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */(";^\u0013F\u000bo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.ITALY_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0013|\u000bd\"s\u0011x\u000br\u0017x"), i, j, 36, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize19 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.JAPANESE_POSTCARD);
      i = (int)mediasize19.getX(25400) * 100;
      j = (int)mediasize19.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0013Z\u0013D\u0017Y\u0017z\u001dY\u0006I\u0013X\u0016");
      spr_u201D_.put(MediaSizeName.JAPANESE_POSTCARD, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("-|\u0017|\tx\u0014x7r\u0014i\u0004|\u0015y"), i, j, 43, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize20 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.JAPANESE_DOUBLE_POSTCARD);
      i = (int)mediasize20.getX(25400) * 100;
      j = (int)mediasize20.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0013Z\u0013D\u0017Y\u0017n\u001d_\u0010F\u0017z\u001dY\u0006I\u0013X\u0016");
      spr_u201D_.put(
         MediaSizeName.JAPANESE_DOUBLE_POSTCARD,
         new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("-|\u0017|\tx\u0014x#r\u0012\u007f\u000bx7r\u0014i\u0004|\u0015y"), i, j, 69, false)
      );
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize21 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.LEDGER);
      i = (int)mediasize21.getX(25400) * 100;
      j = (int)mediasize21.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0017N\u0015O\u0000");
      spr_u201D_.put(MediaSizeName.LEDGER, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("+x\u0003z\u0002o"), i, j, 4, false));
      spr_u2031_.put(s, mediasize);
      MediaSize mediasize22 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_LEGAL);
      i = (int)mediasize22.getX(25400) * 100;
      j = (int)mediasize22.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */(">O\u0015K\u001e");
      spr_u201D_.put(MediaSizeName.NA_LEGAL, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0002z\u0006q"), i, j, 5, false));
      spr_u2031_.put(s, mediasize);
      mediasize3 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_LETTER);
      i = (int)mediasize3.getX(25400) * 100;
      j = (int)mediasize3.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0017^\u0006O\u0000");
      spr_u201D_.put(MediaSizeName.NA_LETTER, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("+x\u0013i\u0002o"), i, j, 1, false));
      spr_u2031_.put(s, mediasize);
      mediasize4 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.MONARCH_ENVELOPE);
      i = (int)mediasize4.getX(25400) * 100;
      j = (int)mediasize4.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("?E\u001cK\u0000I\u001ao\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.MONARCH_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\bs\u0006o\u0004u\"s\u0011x\u000br\u0017x"), i, j, 37, false));
      spr_u2031_.put(s, mediasize);
      mediasize5 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_NUMBER_10_ENVELOPE);
      i = (int)mediasize5.getX(25400) * 100;
      j = (int)mediasize5.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007G\u0010O\u0000\u001bBo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(
         MediaSizeName.NA_NUMBER_10_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")h\n\u007f\u0002oV-\"s\u0011x\u000br\u0017x"), i, j, 20, false)
      );
      spr_u2031_.put(s, mediasize);
      mediasize6 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_NUMBER_11_ENVELOPE);
      i = (int)mediasize6.getX(25400) * 100;
      j = (int)mediasize6.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007G\u0010O\u0000\u001bCo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(
         MediaSizeName.NA_NUMBER_11_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")h\n\u007f\u0002oV,\"s\u0011x\u000br\u0017x"), i, j, 21, false)
      );
      spr_u2031_.put(s, mediasize);
      mediasize7 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_NUMBER_12_ENVELOPE);
      i = (int)mediasize7.getX(25400) * 100;
      j = (int)mediasize7.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007G\u0010O\u0000\u001b@o\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(
         MediaSizeName.NA_NUMBER_12_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")h\n\u007f\u0002oV/\"s\u0011x\u000br\u0017x"), i, j, 22, false)
      );
      spr_u2031_.put(s, mediasize);
      mediasize8 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_NUMBER_14_ENVELOPE);
      i = (int)mediasize8.getX(25400) * 100;
      j = (int)mediasize8.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0007G\u0010O\u0000\u001bFo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(
         MediaSizeName.NA_NUMBER_14_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")h\n\u007f\u0002oV)\"s\u0011x\u000br\u0017x"), i, j, 23, false)
      );
      spr_u2031_.put(s, mediasize);
      mediasize9 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_NUMBER_9_ENVELOPE);
      i = (int)mediasize9.getX(25400) * 100;
      j = (int)mediasize9.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<_\u001fH\u0017XKo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(
         MediaSizeName.NA_NUMBER_9_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0012p\u0005x\u0015$\"s\u0011x\u000br\u0017x"), i, j, 19, false)
      );
      spr_u2031_.put(s, mediasize);
      mediasize10 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.PERSONAL_ENVELOPE);
      i = (int)mediasize10.getX(25400) * 100;
      j = (int)mediasize10.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0017X\u0001E\u001cK\u001eo\u001c\\\u0017F\u001dZ\u0017");
      spr_u201D_.put(MediaSizeName.PERSONAL_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("7x\u0015n\bs\u0006q\"s\u0011x\u000br\u0017x"), i, j, 38, false));
      spr_u2031_.put(s, mediasize);
      mediasize11 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.QUARTO);
      i = (int)mediasize11.getX(25400) * 100;
      j = (int)mediasize11.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0007K\u0000^\u001d");
      spr_u201D_.put(MediaSizeName.QUARTO, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("6h\u0006o\u0013r"), i, j, 15, false));
      spr_u2031_.put(s, mediasize);
      mediasize12 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_10X14_ENVELOPE);
      i = (int)mediasize12.getX(25400) * 100;
      j = (int)mediasize12.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!^\u0013D\u0016K\u0000NC\u001a\n\u001bF");
      spr_u201D_.put(MediaSizeName.NA_10X14_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0013|\ty\u0006o\u0003,WeV)"), i, j, 16, false));
      spr_u2031_.put(s, mediasize);
      mediasize13 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.NA_9X11_ENVELOPE);
      i = (int)mediasize13.getX(25400) * 100;
      j = (int)mediasize13.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0006K\u001cN\u0013X\u0016\u0013\n\u001bC");
      spr_u201D_.put(MediaSizeName.NA_9X11_ENVELOPE, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("4i\u0006s\u0003|\u0015y^eV,"), i, j, 44, false));
      spr_u2031_.put(s, mediasize);
      mediasize14 = mediasize = MediaSize.getMediaSizeForName(MediaSizeName.TABLOID);
      i = (int)mediasize14.getX(25400) * 100;
      j = (int)mediasize14.getY(25400) * 100;
      s = sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("&K\u0010F\u001dC\u0016");
      spr_u201D_.put(MediaSizeName.TABLOID, new sprbjq(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0006\u007f\u000br\u000ey"), i, j, 3, false));
      spr_u2031_.put(s, mediasize);
   }
}
