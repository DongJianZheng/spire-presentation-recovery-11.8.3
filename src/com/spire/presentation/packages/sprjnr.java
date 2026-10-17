package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.GraphicalNodeLocking;

public class sprjnr extends Shape {
   private ExtensionList spr_u201D_;
   private GraphicalNodeLocking spr_u2031_ = new GraphicalNodeLocking();

   public sprjnr(ActiveSlide activeslide, sprohz sprohz, sprtyba sprtyba) {
      super(activeslide);
      this.spr_u201D_ = new ExtensionList();
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_uFE3B_ = sprohz;
      this.spr_u00B6_ = new sprnpz(sprohz.spr_u2120__u253A_/* $VF was: spr℠┺ */("xfrm", s));
      sprygz ax;
      this.spr_u06E9__u253F_/* $VF was: spr۩┿ */(ax = sprohz.spr_u2155__u2591_/* $VF was: spr⅕░ */());
      sprhfr axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("cNvGraphicFramePr", s);
      this.spr_u2031_.spr_u2587__u2539_/* $VF was: spr▇┹ */(axx, "graphicFrameLocks", a);
      this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
   }

   public GraphicalNodeLocking getShapeLocking() {
      return this.spr_u2031_;
   }

   public sprjnr(ShapeCollection shapecollection, sprrvaa sprrvaa, sprgoca sprgoca) {
      super(shapecollection, sprrvaa, sprgoca);
      this.spr_u201D_ = new ExtensionList();
   }

   public sprjnr(ActiveSlide activeslide) {
      super(activeslide);
      this.spr_u201D_ = new ExtensionList();
   }

   @Override
   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      String s1 = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr a;
      (a = this.spr_u2586__u253F_/* $VF was: spr▆┿ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("cNvGraphicFramePr", this.spr_u2586__u253F_/* $VF was: spr▆┿ */().spr_u25A0__u250E_/* $VF was: spr■┎ */()))
         .spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(a, "graphicFrameLocks", s);
      this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
      sprhfr sprhfrx = this.spr_uFE3B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("graphic", s);
      ExtensionList ax = new ExtensionList(this.spr_uFE3B_);
      this.spr_uFE3B_.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_uFE3B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2586__u253F_/* $VF was: spr▆┿ */());
      GraphicFrame axx = this.spr_u2327__u2540_/* $VF was: spr⌧╀ */(this.spr_u2440__u253F_/* $VF was: spr⑀┿ */());
      this.spr_u00B6_.spr_u2476__u2591_/* $VF was: spr⑶░ */(this.spr_uFE3B_, "xfrm", s1, axx.getLeft(), axx.getTop(), axx.getWidth(), axx.getHeight());
      this.spr_uFE3B_.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprhfrx);
      ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_uFE3B_);
      super.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
   }
}
