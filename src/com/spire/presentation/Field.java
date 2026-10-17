package com.spire.presentation;

import com.spire.presentation.packages.sprbcca;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprtua;

public final class Field extends PptObject {
   private sprlzia spr_u2019_;
   public static Field spr_u00B6_ = new Field(MetaCharacterType.SLIDE_NUMER.getValue());
   public static Field spr_u201C_ = new Field(MetaCharacterType.GENERIC_DATE_TIME.getValue());
   public static Field[] spr_u2018_;
   private FieldType spr_u2020_;
   public static Field spr_u2026_ = new Field(MetaCharacterType.HEADER.getValue());
   private TextParagraphProperties spr_u203C_ = new TextParagraphProperties();
   private String spr_u201D_;
   public static Field spr_u2031_ = new Field(MetaCharacterType.FOOTER.getValue());

   public static Field spr_u2523__u322D__u20DF_/* $VF was: spr┣㈭⃟ */(String s) {
      Field field = new Field(MetaCharacterType.RTF_FORMAT_DATE_TIME.getValue());
      field.spr_u201D_ = s;
      return field;
   }

   public void spr_u2544__u2157_/* $VF was: spr╄⅗ */(sprlzia sprlzia) {
      this.spr_u2019_ = sprlzia;
   }

   public void setType(FieldType fieldtype) {
      this.spr_u2020_ = fieldtype;
   }

   public TextParagraphProperties spr_u25A8__u2586_/* $VF was: spr▨▆ */() {
      return this.spr_u203C_;
   }

   public Field(int i) {
      this.spr_u2020_ = new FieldType(this.spr_u2585__u2157_/* $VF was: spr▅⅗ */(i));
      this.spr_u2019_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */();
   }

   private Field(int metaCharacter, int index) {
      this.spr_u2020_ = new FieldType(this.spr_u2585__u2157_/* $VF was: spr▅⅗ */(metaCharacter) + index);
      this.spr_u2019_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */();
   }

   static {
      Field[] afield = new Field[13];
      boolean flag = true;
      boolean flag1 = false;
      afield[0] = new Field(MetaCharacterType.DATE_TIME.getValue(), 0);
      afield[1] = new Field(MetaCharacterType.DATE_TIME.getValue(), 1);
      afield[2] = new Field(MetaCharacterType.DATE_TIME.getValue(), 2);
      afield[3] = new Field(MetaCharacterType.DATE_TIME.getValue(), 3);
      afield[4] = new Field(MetaCharacterType.DATE_TIME.getValue(), 4);
      afield[5] = new Field(MetaCharacterType.DATE_TIME.getValue(), 5);
      afield[6] = new Field(MetaCharacterType.DATE_TIME.getValue(), 6);
      afield[7] = new Field(MetaCharacterType.DATE_TIME.getValue(), 7);
      afield[8] = new Field(MetaCharacterType.DATE_TIME.getValue(), 8);
      afield[9] = new Field(MetaCharacterType.DATE_TIME.getValue(), 9);
      afield[10] = new Field(MetaCharacterType.DATE_TIME.getValue(), 10);
      afield[11] = new Field(MetaCharacterType.DATE_TIME.getValue(), 11);
      afield[12] = new Field(MetaCharacterType.DATE_TIME.getValue(), 12);
      spr_u2018_ = afield;
   }

   public FieldType getType() {
      return this.spr_u2020_;
   }

   public void spr_u2511__u2158_/* $VF was: spr┑⅘ */(Field field1) {
      Field field2;
      label13: {
         try {
            this.spr_u203C_.spr_u258E__u3027_/* $VF was: spr▎〧 */(field1.spr_u203C_);
         } catch (DocumentEditException documenteditexception) {
            field2 = this;
            documenteditexception.printStackTrace();
            break label13;
         }

         field2 = this;
      }

      field2.spr_u2020_ = field1.spr_u2020_;
      this.spr_u2019_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */();
   }

   public String spr_u2585__u2157_/* $VF was: spr▅⅗ */(int i) {
      String s = "";
      switch (i) {
         case 0:

            s = FieldType.spr_u2500__u2540_/* $VF was: spr─╀ */().spr_u2447__u2158_/* $VF was: spr⑇⅘ */();
         default:
            return s;
         case 1:
            return FieldType.getDateTime().spr_u2447__u2158_/* $VF was: spr⑇⅘ */();
         case 2:
            return sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002P\u000bP\u0017\\\u0006Q\u0004A\u0000A\fX\u0000");
         case 3:
            s = "footer";
            return "footer";
         case 4:
            s = "header";
            return "header";
         case 5:
            return sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("k!\u007f3v't4m1x!|!p8|");
      }
   }

   public static Field spr_u2042__u322C__u20DD_/* $VF was: spr⁂㈬⃝ */(int i) {
      return i >= 0 && i < spr_u2018_.length ? spr_u2018_[i] : new Field(MetaCharacterType.DATE_TIME.getValue(), i);
   }

   public boolean spr_u224C__u2157_/* $VF was: spr≌⅗ */() {
      return this.getType()
            .spr_u2447__u2158_/* $VF was: spr⑇⅘ */()
            .equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002P\u000bP\u0017\\\u0006Q\u0004A\u0000A\fX\u0000"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0)"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004A\u0000A\fX\u0000"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0("))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001T\u0011P\u0011\\\bPW"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0*"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001T\u0011P\u0011\\\bPQ"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0,"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001T\u0011P\u0011\\\bPS"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0."))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001T\u0011P\u0011\\\bP]"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("}4m0m<t0 "))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004A\u0000A\fX\u0000\u0004U"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("1x!|!p8|d("))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0004A\u0000A\fX\u0000\u0004W"))
         || this.getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equalsIgnoreCase(sprbcca.spr_u2156__u201C_/* $VF was: spr⅖“ */("1x!|!p8|d*"));
   }

   public Field(FieldType fieldtype) {
      this.spr_u2020_ = fieldtype;
      this.spr_u2019_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */();
   }

   public Field(Field field1) {
      this.spr_u2511__u2158_/* $VF was: spr┑⅘ */(field1);
   }

   public sprlzia spr_u2590__u2157_/* $VF was: spr▐⅗ */() {
      return this.spr_u2019_;
   }
}
