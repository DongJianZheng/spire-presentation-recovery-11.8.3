package com.spire.presentation.packages;

import com.spire.presentation.Shape;
import com.spire.presentation.ShapeStyleEx;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import java.lang.reflect.InvocationTargetException;

public class sprair extends sprbgr {
   private static final sprusca spr_u00AC_;
   public sprcir spr_uFE3B_;
   public sprecz spr_u203B_;
   public String spr_u00A7_ = "0";
   public sprvnr spr_u2046_;
   public sprhfr spr_u2122_;
   public sprhfr spr_u2021_;
   public sprhfr spr_u2022_;
   public sprhfr spr_u00AE_;
   public sprclr spr_u00A9_;
   public String spr_u2019_ = "";
   public sprair spr_u00B6_;
   public sprhfr spr_u201C_;
   public TextLineFormat spr_u2018_;
   public sprhfr spr_u2020_;
   public FillFormat spr_u2026_;
   public sprxbca spr_u203C_;
   public sprzmr spr_u201D_;
   public spruxq spr_u2031_;

   public sprzmr spr_u201C__u2540_/* $VF was: spr“╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u2557__u253D_/* $VF was: spr╗┽ */() {
      return this.spr_u2019_;
   }

   public void spr_u2019__u2540_/* $VF was: spr’╀ */(String s) {
      this.spr_u2019_ = s;
   }

   public void spr_u2591__u253F_/* $VF was: spr░┿ */(sprhfr sprhfr) throws sprpvaa {
      this.spr_u00A7_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("cxnId", "", "0");
      this.spr_u2019_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("modelId");
      sprair sprair;
      switch (spr_u00AC_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("type", "", "node"))) {
         case 0:
            sprair = this;


            this.spr_u00A9_ = sprclr.spr_u201C_;
            break;
         case 1:
            sprair = this;
            this.spr_u00A9_ = sprclr.spr_u2031_;
            break;
         case 2:
            sprair = this;
            this.spr_u00A9_ = sprclr.spr_u2020_;
            break;
         case 3:
            sprair = this;
            this.spr_u00A9_ = sprclr.spr_u00B6_;
            break;
         case 4:
            sprair = this;
            this.spr_u00A9_ = sprclr.spr_u203C_;
            break;
         case 5:
            this.spr_u00A9_ = sprclr.spr_u201D_;
         default:
            sprair = this;
      }

      sprair.spr_u201D_.spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("prSet", "http://schemas.openxmlformats.org/drawingml/2006/diagram"));
      this.spr_u203B_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      if (this.spr_u203B_ != null) {
         String[] astring = new String[6];
         boolean flag = true;
         astring[0] = "noFill";
         astring[1] = "blipFill";
         astring[2] = "gradFill";
         astring[3] = "pattFill";
         astring[4] = "solidFill";
         astring[5] = "grpFill";
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = new FillFormat(null);
         }

         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u203B_);
         sprhfr sprhfrx;
         if ((sprhfrx = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            if (this.spr_u2018_ == null) {
               this.spr_u2018_ = new TextLineFormat(null);
            }

            this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         }

         this.spr_u2122_ = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2020_ = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("scene3d", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u00AE_ = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("sp3d", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2021_ = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("prstGeom", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2022_ = this.spr_u203B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("xfrm", "http://schemas.openxmlformats.org/drawingml/2006/main");
      }

      try {
         this.spr_u203C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "t", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      } catch (Exception exception) {
         throw new sprpvaa("", exception);
      }

      this.spr_u201C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
   }

   public void spr_u215E__u253F_/* $VF was: spr⅞┿ */(ShapeStyleEx shapestyleex) {
      if (this.spr_u201D_ != null && this.spr_u201D_.spr_u2031_ != null) {
         shapestyleex.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u201D_.spr_u2031_);
      }
   }

   public sprair(sprhfr sprhfr) throws sprpvaa {
      this.spr_u00A9_ = sprclr.spr_u2020_;
      this.spr_u201D_ = new sprzmr();
      this.spr_u203C_ = new sprxbca(null);
      this.spr_uFE3B_ = new sprcir();
      this.spr_u2046_ = new sprvnr();
      this.spr_u2031_ = new spruxq();
      if (sprhfr != null) {
         this.spr_u2591__u253F_/* $VF was: spr░┿ */(sprhfr);
      }
   }

   public String spr_u2595__u253F_/* $VF was: spr▕┿ */() {
      return this.spr_u00A7_;
   }

   public void spr_u2547__u253F_/* $VF was: spr╇┿ */(sprxbca sprxbca) {
      if (sprxbca == null) {
         new NullPointerException("value");
      }

      this.spr_u203C_ = sprxbca;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("modelId", this.spr_u2019_);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("cxnId", "", this.spr_u00A7_, "0");
      sprair sprair;
      switch (sprgjr.spr_u2031_[this.spr_u00A9_.ordinal()]) {
         case 1:

            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "asst", "node");
            sprair = this;
            break;
         case 2:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "doc", "node");
            sprair = this;
            break;
         case 3:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "node", "node");
            sprair = this;
            break;
         case 4:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "parTrans", "node");
            sprair = this;
            break;
         case 5:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "pres", "node");
            sprair = this;
            break;
         case 6:
            sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", "sibTrans", "node");
         default:
            sprair = this;
      }

      sprair.spr_u201D_.spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("prSet", "http://schemas.openxmlformats.org/drawingml/2006/diagram"));
      sprhfr.spr_u00AC__u253B_/* $VF was: spr¬┻ */("spPr", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      if (this.spr_u203B_ != null) {
         this.spr_u203B_.spr_u2539__u253B_/* $VF was: spr┹┻ */();
         if (this.spr_u2022_ != null) {
            this.spr_u203B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2022_);
         }

         if (this.spr_u2021_ != null) {
            this.spr_u203B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2021_);
         }

         if (this.spr_u2026_ != null) {
            this.spr_u2026_.spr_u203B__u253A_/* $VF was: spr※┺ */(this.spr_u203B_);
         }

         if (this.spr_u2018_ != null && this.spr_u2018_.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            this.spr_u2018_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(this.spr_u203B_, "ln");
         }

         if (this.spr_u2122_ != null) {
            this.spr_u203B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2122_);
         }

         if (this.spr_u2020_ != null) {
            this.spr_u203B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
         }

         if (this.spr_u00AE_ != null) {
            this.spr_u203B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00AE_);
         }
      }

      if (this.spr_u203B_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203B_);
      }

      this.spr_u203C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "t", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "asst";
      astring[1] = "doc";
      astring[2] = "node";
      astring[3] = "parTrans";
      astring[4] = "pres";
      astring[5] = "sibTrans";
      spr_u00AC_ = new sprusca(astring);
   }

   public void spr_u251E__u253F_/* $VF was: spr┞┿ */(String s) {
      this.spr_u00A7_ = s;
   }

   public void spr_u258C__u253F_/* $VF was: spr▌┿ */(Shape shape, spremr spremr) {
      if (shape.getFill().getFillType() != FillFormatType.UN_DEFINED) {
         spremr.spr_u2533__u253F_/* $VF was: spr┳┿ */().spr_u2589__u2539_/* $VF was: spr▉┹ */(shape.getFill());
      }

      if (shape.getLine().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
         spremr.spr_u322C__u20DD__u253E_/* $VF was: spr㈬⃝┾ */().spr_u232C__u3028_/* $VF was: spr⌬〨 */(shape.getLine());
      }
   }

   public sprxbca spr_u00A9__u253F_/* $VF was: spr©┿ */() {
      return this.spr_u203C_;
   }
}
