package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;
import java.util.Vector;

public class sprlmfa implements RenderedImage {
   private int spr_u2020_;
   private String[] spr_u2026_;
   public BufferedImage spr_u203C_;
   private int spr_u201D_;
   public RenderingHints spr_u2031_;

   @Override
   public WritableRaster copyData(WritableRaster writableraster) {
      return this.spr_u203C_.copyData(writableraster);
   }

   @Override
   public int getTileGridYOffset() {
      return this.spr_u201D_;
   }

   public sprlmfa(BufferedImage bufferedimage, int i, int j, RenderingHints renderinghints) {
      this.spr_u2020_ = i;
      this.spr_u201D_ = j;
      this.spr_u203C_ = bufferedimage;
      this.spr_u2031_ = renderinghints;
      String[] astring = bufferedimage.getPropertyNames();
      if (this.spr_u2031_ == null) {
         this.spr_u2026_ = astring;
      } else {
         boolean flag1;
         label46: {
            boolean flag = false;
            int k;
            if (astring != null) {
               for (int k1 = k = 0; k1 < astring.length; k1 = ++k) {
                  if (sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u000f?\u0012\"\u0019>\u0004\"\u0003#\u00104\u0002").equals(this.spr_u2026_[k])) {
                     flag1 = flag = true;
                     break label46;
                  }
               }
            }

            flag1 = flag;
         }

         if (!flag1) {
            String[] astring1 = new String[astring != null ? astring.length + 1 : 1];
            boolean flag2 = true;
            this.spr_u2026_ = astring1;
            int l;
            if (astring != null) {
               for (int i1 = l = 0; i1 < astring.length; i1 = l) {
                  int j1 = l;
                  String s = astring[l];
                  l++;
                  this.spr_u2026_[j1] = s;
               }
            }

            this.spr_u2026_[this.spr_u2026_.length - 1] = sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u000f.\u00123\u0019/\u00043\u00032\u0010%\u0002");
         } else {
            this.spr_u2026_ = astring;
         }
      }
   }

   @Override
   public int getMinTileX() {
      return 0;
   }

   @Override
   public int getMinTileY() {
      return 0;
   }

   @Override
   public SampleModel getSampleModel() {
      return this.spr_u203C_.getSampleModel();
   }

   @Override
   public String[] getPropertyNames() {
      return this.spr_u2026_;
   }

   @Override
   public int getTileWidth() {
      return this.spr_u203C_.getTileWidth();
   }

   @Override
   public int getNumXTiles() {
      return this.spr_u203C_.getNumXTiles();
   }

   @Override
   public Raster getData(Rectangle rectangle) {
      Rectangle rectangle1 = new Rectangle(rectangle.x - this.spr_u2020_, rectangle.y - this.spr_u201D_, rectangle.width, rectangle.height);
      return this.spr_u203C_.getData(rectangle1).createTranslatedChild(this.spr_u2020_, this.spr_u201D_);
   }

   @Override
   public Vector getSources() {
      Vector vector = new Vector(1);
      vector.add(this.spr_u203C_);
      return vector;
   }

   @Override
   public int getMinX() {
      return this.spr_u2020_;
   }

   @Override
   public Raster getTile(int i, int j) {
      return this.spr_u203C_.getTile(i, j).createTranslatedChild(this.spr_u2020_, this.spr_u201D_);
   }

   @Override
   public int getNumYTiles() {
      return this.spr_u203C_.getNumYTiles();
   }

   @Override
   public ColorModel getColorModel() {
      return this.spr_u203C_.getColorModel();
   }

   @Override
   public int getTileGridXOffset() {
      return this.spr_u2020_;
   }

   public sprlmfa(BufferedImage bufferedimage, int i, int j) {
      this(bufferedimage, i, j, null);
   }

   @Override
   public int getWidth() {
      return this.spr_u203C_.getWidth();
   }

   @Override
   public Raster getData() {
      return this.spr_u203C_.getData().createTranslatedChild(this.spr_u2020_, this.spr_u201D_);
   }

   @Override
   public int getMinY() {
      return this.spr_u201D_;
   }

   @Override
   public int getHeight() {
      return this.spr_u203C_.getHeight();
   }

   @Override
   public int getTileHeight() {
      return this.spr_u203C_.getTileHeight();
   }

   @Override
   public Object getProperty(String s) {
      if (sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u000f?\u0012\"\u0019>\u0004\"\u0003#\u00104\u0002").equals(s)) {
         return this.spr_u2031_ != null ? this.spr_u2031_ : Image.UndefinedProperty;
      } else {
         return this.spr_u203C_.getProperty(s);
      }
   }
}
