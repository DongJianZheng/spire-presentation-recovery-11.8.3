package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Map.Entry;

public class sprfhga implements spryra {
   public final sprvdga spr_u203C_;

   private Entry spr_u2026_;
   private Iterator spr_u201D_;
   private int spr_u2031_;

   @Override
   public void remove() {
      this.spr_u201D_.remove();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2031_ != this.spr_u203C_.spr_u201D_/* $VF was: spr” */()) {
         throw new spreica(sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wfxeqj``{g4~uz4d{m}o}lp24lz|ylfh``{g4fdlfh``{g4dup4g{}4lllw|`l"));
      } else {
         return this.spr_u201D_.hasNext();
      }
   }

   public sprfhga(sprvdga sprvdga) {
      this.spr_u203C_ = sprvdga;
      this.spr_u2026_ = null;
      this.spr_u2031_ = this.spr_u203C_.spr_u201D_/* $VF was: spr” */();
      this.spr_u201D_ = this.spr_u203C_.entrySet().iterator();
   }

   @Override
   public Object next() {
      Object object;
      this.spr_u2026_ = (Entry)(object = this.spr_u201D_.next());
      return object;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2026_ == null) {
         throw new spreica(sprfpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("F,v/f0b6j-mbk#pbf+w*f0#,l6#1w#q6f&#-qbk#pbb.q'b&zbe+m+p*f&"));
      } else {
         return this.spr_u2026_.getValue();
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = this.spr_u203C_.entrySet().iterator();
      this.spr_u2026_ = null;
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u2026_ == null) {
         throw new spreica(sprqega.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qgadq{u}}fz)|hg)q``aq{4g{}4z`hf}qm4ff)|hg)ueflumm)r`z`gaqm"));
      } else {
         return this.spr_u2026_.getKey();
      }
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      if (this.spr_u2026_ == null) {
         throw new spreica(sprfpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("F,v/f0b6j-mbk#pbf+w*f0#,l6#1w#q6f&#-qbk#pbb.q'b&zbe+m+p*f&"));
      } else {
         return new sprnyja(this.spr_u2026_.getKey(), this.spr_u2026_.getValue());
      }
   }
}
