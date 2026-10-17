package com.spire.presentation.packages;

public class sprtgm extends sprqqe implements sprlm {
   public sprxgf spr_u201D_;
   public sprco spr_u2031_;

   public sprtgm(sprhem sprhem) {
      this.spr_u2031_ = sprhem;
      this.spr_u201D_ = new sprycn(false, 0, this.spr_u2031_);
   }

   public sprtgm(spraem spraem) {
      this.spr_u2031_ = spraem;
      this.spr_u201D_ = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }

   public sprco spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   public static sprtgm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
   }

   public static sprtgm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprtgm) {
         return (sprtgm)object;
      } else if (object instanceof sprhem) {
         return new sprtgm(sprhem.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else if (object instanceof spraem) {
         return new sprtgm((spraem)object);
      } else if (object instanceof sprnvm) {
         return new sprtgm(sprhem.spr_u250B__u222D_/* $VF was: spr┋∭ */((sprnvm)object, false));
      } else if (object instanceof sprszm) {
         return new sprtgm(spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("[DEDA]@\nAHDOM^\u000eC@\nHKM^AXW\u0010\u000e"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }
}
