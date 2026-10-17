package com.spire.presentation.data.table;

import com.spire.presentation.packages.sprquy;
import com.spire.presentation.packages.sprrhq;

public class DataTypes {
   public static final int DATATABLE_FLOAT = 6;
   public static final int DATATABLE_BYTES = 12;
   public static final int DATATABLE_BIGDECIMAL = 13;
   public static final int DATATABLE_LONG = 5;
   public static final int DATATABLE_STRING = 1;
   public static final int DATATABLE_BYTE = 11;
   public static final int DATATABLE_DOUBLE = 7;
   public static final int DATATABLE_OBJECT = 0;
   public static final int DATATABLE_TIME = 9;
   public static final String[] spr_u2031_;
   public static final int DATATABLE_DATE = 8;
   public static final int DATATABLE_BOOLEAN = 2;
   public static final int DATATABLE_TIMESTAMP = 10;
   public static final int DATATABLE_INT = 4;
   public static final int DATATABLE_SHORT = 3;

   public static String getDataTypeName(int i) {
      return spr_u2530__u2540_/* $VF was: spr┰╀ */(i) ? spr_u2031_[i] : null;
   }

   static {
      String[] astring = new String[14];
      boolean flag = true;
      astring[0] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000%\u0005\"\f3");
      astring[1] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("k!j<v2");
      astring[2] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0000(\u0003\"\u000e)");
      astring[3] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&p:j!");
      astring[4] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u00013");
      astring[5] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("t:v2");
      astring[6] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0003(\u000e3");
      astring[7] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|:m7t0");
      astring[8] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b&\u001b\"");
      astring[9] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l<u0");
      astring[10] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0006*\n4\u001b&\u00027\u0003\"");
      astring[11] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z,l0");
      astring[12] = sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u00163\n4");
      astring[13] = sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("z<\u007f1}6q8y9");
      spr_u2031_ = astring;
   }

   public static boolean spr_u2530__u2540_/* $VF was: spr┰╀ */(int i) {
      return i > -1 && i < 14;
   }
}
