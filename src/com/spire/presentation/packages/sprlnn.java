package com.spire.presentation.packages;

@sprtea
public class sprlnn extends sprcrn {
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   public sprlnn(sprgdo sprgdo, byte[] abyte, int i, int j, boolean k) {
      super(sprgdo);
      this.spr_u2026_ = abyte;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = (boolean)k;
   }

   @Override
   public void spr_u2516__u250C_/* $VF was: spr┖┌ */() {
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, this.spr_u2026_.length);
   }

   @sprtea
   @Override
   public spruao spr_u3027__u250A_/* $VF was: spr〧┊ */() {
      sprrdo sprrdo = new sprrdo();
      sprrdo.spr_u2021__u2510_/* $VF was: spr‡┐ */(8);
      sprrdo.spr_u2247__u2510_/* $VF was: spr≇┐ */(this.spr_u201D_);
      sprrdo.spr_u203C__u250D_/* $VF was: spr‼┍ */(1);
      sprrdo.spr_u2508__u250D_/* $VF was: spr┈┍ */(true);
      return sprrdo;
   }

   @sprtea
   @Override
   public void spr_u2476__u250C_/* $VF was: spr⑶┌ */(spryjn spryjn) {
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%|sXo"), sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001fY%|\"u3"));
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Y]h\\sXo"), sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u000e{&q\""));
      spryjn.spr_u2525__u250B_/* $VF was: spr┥┋ */(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007]An\\b"), this.spr_u201D_);
      spryjn.spr_u2525__u250B_/* $VF was: spr┥┋ */(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("h^\"\u007f ~3"), this.spr_u203C_);
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%keDeZYXkKo"), sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("hR\"`.u\"Q5w>"));
      spryjn.spr_u2525__u250B_/* $VF was: spr┥┋ */("/BitsPerComponent", 8);
      if (this.spr_u2031_) {
         spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007GI~\\o"), sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c&g&g&\u001a"));
      }
   }
}
