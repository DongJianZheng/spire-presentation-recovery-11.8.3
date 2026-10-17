package com.spire.presentation;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprdeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprsky;
import com.spire.presentation.packages.sprzpf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class SectionList {
   private sprkyq spr_u00B6_;
   public sprhfr spr_u201C_;
   private String spr_u2018_;
   private List<Section> spr_u2020_;
   public Presentation spr_u2026_;
   private List<Object> spr_u203C_;
   private String spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   private boolean spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws Exception {
      if (sprhfr != null) {
         if (this.spr_u2020_.size() == 0) {
            sprhfr sprhfrx;
            if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fd\u000fu\u0005n\u0002M\u001fu"), this.spr_u201D_)) != null) {
               sprhfr.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprhfrx);
            }
         } else {
            sprhfr.spr_u00AC__u253B_/* $VF was: spr¬┻ */(sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("h<x-r6u\u0015h-"), this.spr_u201D_);
            sprhfr sprhfrx;
            (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fd\u000fu\u0005n\u0002M\u001fu"), this.spr_u201D_))
               .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("!v5u*!)*m"), this.spr_u201D_);

            Iterator ax;
            for (Iterator iterator1 = ax = this.spr_u2020_.iterator(); iterator1.hasNext(); iterator1 = ax) {
               ((Section)ax.next()).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            }
         }
      }
   }

   public void spr_u25A9__u250E_/* $VF was: spr▩┎ */() {
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         if (iterator.next() instanceof Section) {
            iterator.remove();
         }
      }

      this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
   }

   public void spr_u251F__u2153_/* $VF was: spr┟⅓ */(int i, ISlide islide) {
      if (this.spr_u2031_) {
         int a;
         if ((a = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(islide)) != -1) {
            this.spr_u203C_.remove(a);
            this.spr_u258D__u2153_/* $VF was: spr▍⅓ */(i, islide);
         }
      }
   }

   public void spr_u00A9__u2154_/* $VF was: spr©⅔ */(Presentation presentation) {
      int i1 = 0;
      this.spr_u2026_ = presentation;
      this.spr_u203C_.clear();

      for (int a = 0; i1 < this.spr_u2020_.size(); i1 = ++a) {
         Section section = this.spr_u2020_.get(a);
         this.spr_u203C_.add(section);
         Object[] ax = section.getSlideIdList().toArray();
         int j = ax.length;

         int axx;
         for (int l = axx = 0; l < j; l = ++axx) {
            Object object = ax[axx];
            ISlide axxx;
            if ((axxx = presentation.findSlide(((Long)object).intValue())) != null) {
               this.spr_u203C_.add(axxx);
            }
         }
      }

      if (this.spr_u2020_.size() == 0 && this.spr_u2026_.getSlides().size() > 0) {
         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u2026_.getSlides().iterator();

         while (iterator1.hasNext()) {
            iterator1 = iterator;
            Object object1 = iterator.next();
            this.spr_u203C_.add(object1);
         }
      }

      this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
   }

   public SectionList() {
      this.spr_u2020_ = new ArrayList<>();
      this.spr_u203C_ = new LinkedList<>();
      this.spr_u2018_ = "{521415D9-36F7-43E2-AB2F-B90AF26B5E84}";
      this.spr_u2031_ = true;
   }

   public void spr_u2523__u2153_/* $VF was: spr┣⅓ */(ExtensionList extensionlist) throws Exception {
      if (this.spr_u201C_ == null && this.spr_u2020_.size() > 0) {
         this.spr_u201C_ = extensionlist.spr_u2440__u2539_/* $VF was: spr⑀┹ */(this.spr_u2018_);
         this.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
      }

      this.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u201C_);
   }

   public Section get(int i) {
      return this.spr_u2020_.get(i);
   }

   public ISlide spr_u2159__u3028_/* $VF was: spr⅙〨 */(Section section, int i, ISlide islide) {
      if (i >= 0 && i <= section.getSlideIdList().size()) {
         this.spr_u2031_ = false;
         int j = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(section) + i + 1;
         int k = 0;

         int a;
         for (int i1 = a = 0; i1 < j; i1 = ++a) {
            if (this.spr_u203C_.get(a) instanceof ISlide) {
               k++;
            }
         }

         SectionList sectionlist1;
         label24: {
            try {
               this.spr_u2026_.getSlides().insert(k, islide);
            } catch (Exception exception) {
               sectionlist1 = this;
               exception.printStackTrace();
               break label24;
            }

            sectionlist1 = this;
         }

         sectionlist1.spr_u203C_.add(j, this.spr_u2026_.getSlides().get(k));
         this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         this.spr_u2031_ = true;
         return this.spr_u2026_.getSlides().get(k);
      } else {
         throw new sprdeja();
      }
   }

   public Section spr_u251F__u2521_/* $VF was: spr┟┡ */(int i, String s) {
      if (i >= 0 && i <= this.spr_u2020_.size()) {
         int j = 0;
         int k = this.spr_u203C_.size();
         ArrayList arraylist = new ArrayList();
         int a = 0;
         int i1 = this.spr_u203C_.size();

         for (int j1 = a; j1 < i1; j1 = ++a) {
            if (this.spr_u203C_.get(a) instanceof Section) {
               arraylist.add(a);
            }
         }

         arraylist.add(this.spr_u203C_.size());
         Section section = new Section(this, s);
         this.spr_u203C_.add((Integer)arraylist.get(i), section);
         this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         return section;
      } else {
         throw new sprdeja();
      }
   }

   public int spr_u201C__u2153_/* $VF was: spr“⅓ */(Section section) {
      return this.spr_u2020_.indexOf(section);
   }

   public void spr_u2153__u2153_/* $VF was: spr⅓⅓ */(ExtensionList extensionlist) {
      if (extensionlist != null) {
         sprhfr sprhfr = null;
         Iterator iterator = extensionlist.spr_u257D__u2539_/* $VF was: spr╽┹ */().iterator();

         while (iterator.hasNext()) {
            Object a;
            if ((a = iterator.next()) instanceof sprhfr) {
               if ((sprhfr = (sprhfr)a).spr_u2120__u253A_/* $VF was: spr℠┺ */(sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fd\u000fu\u0005n\u0002M\u001fu"), this.spr_u201D_) != null) {
                  break;
               }

               sprhfr = null;
            }
         }

         if (sprhfr != null) {
            this.spr_u25A5__u2539_/* $VF was: spr▥┹ */(this.spr_u201C_ = sprhfr, "http://schemas.microsoft.com/office/powerpoint/2010/main");
         }
      }
   }

   public void spr_u2157__u2153_/* $VF was: spr⅗⅓ */() {
      if (this.spr_u2031_) {
         int a;
         for (int j = a = this.spr_u203C_.size(); j >= 0; j = ++a) {
            if (this.spr_u203C_.get(a) instanceof ISlide) {
               this.spr_u203C_.remove(a);
               this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
            }
         }
      }
   }

   public void spr_u2584__u2153_/* $VF was: spr▄⅓ */(int i) {
      Section selected = this.spr_u2020_.get(i);
      int mixedIndex = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(selected);
      Section neighbor = null;
      int neighborIndex = -1;
      int scan = mixedIndex + 1;
      while (scan < this.spr_u203C_.size()) {
         Object item = this.spr_u203C_.get(scan);
         if (item instanceof Section) {
            neighbor = (Section)item;
            neighborIndex = scan;
            break;
         }
         scan++;
      }
      if (neighbor != null) {
         this.spr_u203C_.set(neighborIndex, selected);
         this.spr_u203C_.set(mixedIndex, neighbor);
         this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         ISlide[] neighborSlides = neighbor.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();
         ISlide[] selectedSlides = selected.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();
         for (int slideIndex = 0; slideIndex < neighborSlides.length; slideIndex++) {
            selected.spr_u251F__u2153_/* $VF was: spr┟⅓ */(slideIndex, neighborSlides[slideIndex]);
         }
         for (int slideIndex = 0; slideIndex < selectedSlides.length; slideIndex++) {
            neighbor.spr_u251F__u2153_/* $VF was: spr┟⅓ */(slideIndex, selectedSlides[slideIndex]);
         }
      }
   }

   public void spr_u2019__u2154_/* $VF was: spr’⅔ */(int i) {
      Section selected = this.spr_u2020_.get(i);
      int mixedIndex = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(selected);
      Section neighbor = null;
      int neighborIndex = -1;
      int scan = mixedIndex - 1;
      while (scan >= 0) {
         Object item = this.spr_u203C_.get(scan);
         if (item instanceof Section) {
            neighbor = (Section)item;
            neighborIndex = scan;
            break;
         }
         scan--;
      }
      if (neighbor != null) {
         this.spr_u203C_.set(neighborIndex, selected);
         this.spr_u203C_.set(mixedIndex, neighbor);
         this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         ISlide[] neighborSlides = neighbor.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();
         ISlide[] selectedSlides = selected.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();
         for (int slideIndex = 0; slideIndex < neighborSlides.length; slideIndex++) {
            selected.spr_u251F__u2153_/* $VF was: spr┟⅓ */(slideIndex, neighborSlides[slideIndex]);
         }
         for (int slideIndex = 0; slideIndex < selectedSlides.length; slideIndex++) {
            neighbor.spr_u251F__u2153_/* $VF was: spr┟⅓ */(slideIndex, selectedSlides[slideIndex]);
         }
      }
   }

   public int getCount() {
      return this.spr_u2020_.size();
   }

   public void spr_u258D__u2153_/* $VF was: spr▍⅓ */(int i, ISlide islide) {
      if (!this.spr_u2031_) return;
      int slideOrdinal = 0;
      int insertionIndex = 0;
      int scan = 0;
      int mixedSize = this.spr_u203C_.size();
      while (scan < mixedSize) {
         if (this.spr_u203C_.get(scan) instanceof ISlide) {
            slideOrdinal++;
            if (slideOrdinal == i) {
               insertionIndex = scan + 1;
               break;
            }
         }
         scan++;
      }
      this.spr_u203C_.add(insertionIndex, islide);
      this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
   }

   public void spr_u2516__u2153_/* $VF was: spr┖⅓ */(ISlide islide) {
      if (this.spr_u2031_) {
         if (this.spr_u203C_.contains(islide)) {
            this.spr_u203C_.remove(islide);
            this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         }
      }
   }

   public void spr_u258C__u2153_/* $VF was: spr▌⅓ */(Section section, int i, ISlide islide) {
      if (i >= 0 && i <= section.getSlideIdList().size()) {
         this.spr_u2031_ = false;
         int a = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(section) + i + 1;
         int k = this.spr_u2026_.getSlides().indexOf(islide);
         int l = 0;

         int ax;
         for (int k1 = ax = 0; k1 < a; k1 = ++ax) {
            if (this.spr_u203C_.get(ax) instanceof ISlide && this.spr_u203C_.get(ax) != islide) {
               l++;
            }
         }

         this.spr_u203C_.add(a, islide);

         for (int j1 = ax = this.spr_u203C_.size() - 1; j1 >= 0; j1 = --ax) {
            if (this.spr_u203C_.get(ax) == islide && ax != a) {
               this.spr_u203C_.remove(ax);
            }
         }

         SectionList sectionlist1;
         label35: {
            try {
               this.spr_u2026_.getSlides().Move(l, k);
            } catch (DocumentEditException documenteditexception) {
               sectionlist1 = this;
               documenteditexception.printStackTrace();
               break label35;
            }

            sectionlist1 = this;
         }

         sectionlist1.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
         this.spr_u2031_ = true;
      } else {
         throw new sprdeja();
      }
   }

   public void spr_u2447__u2154_/* $VF was: spr⑇⅔ */(Section section, int i) {
      int a = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(section) + i + 1;
      Object ax = this.spr_u203C_.get(a);
      this.spr_u2026_.getSlides().remove((ISlide)ax);
   }

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      this.spr_u201D_ = s;
      this.spr_u2536__u253A_/* $VF was: spr┶┺ */(
         sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fd\u000fu\u0005n\u0002M\u001fu"), s), sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
      );
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      Section a;
      if ((a = this.spr_u2020_.get(i)) != this.spr_u203C_.get(0)) {
         this.spr_u203C_.remove(a);
         this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
      }
   }

   public Section spr_u253F__u2523_/* $VF was: spr┿┣ */(String s) {
      Section section = new Section(this, s);
      this.spr_u203C_.add(section);
      this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
      return section;
   }

   public void spr_u2536__u253A_/* $VF was: spr┶┺ */(sprhfr sprhfr, sprkyq sprkyq) {
      this.spr_u00B6_ = sprkyq;
      if (sprhfr != null) {
         Iterator iterator = sprhfr.spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

         label26:
         while (true) {
            Iterator iterator1 = iterator;

            while (iterator1.hasNext()) {
               sprhfr sprhfrx;
               if ((sprhfrx = (sprhfr)((sprkgr)iterator.next())) == null) {
                  continue label26;
               }

               if (!"section".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  iterator1 = iterator;
               } else {
                  this.spr_u2020_.add(new Section(this, sprhfrx));
                  iterator1 = iterator;
               }
            }

            return;
         }
      }
   }

   public Section add(String s, ISlide islide) {
      Section section = new Section(this, s);
      int a;
      if ((a = this.spr_u232C__u2154_/* $VF was: spr⌬⅔ */(islide)) == -1) {
         throw new sprawja();
      }

      this.spr_u203C_.add(a, section);
      this.spr_u2547__u2153_/* $VF was: spr╇⅓ */();
      return section;
   }

   private void spr_u2547__u2153_/* $VF was: spr╇⅓ */() {
      this.spr_u2020_.clear();
      Section initial = new Section(this, sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("麁访苛"));
      Section current = initial;
      for (Object item : this.spr_u203C_) {
         if (item instanceof Section) {
            current = (Section)item;
            current.spr_u222D_/* $VF was: spr∭ */();
            this.spr_u2020_.add(current);
         } else {
            ISlide slide = (ISlide)item;
            current.getSlideIdList().add(slide.getSlideID());
         }
      }
      if (this.spr_u2020_.size() > 0 && initial.getSlideIdList().size() > 0) {
         this.spr_u203C_.add(0, initial);
         this.spr_u2020_.add(0, initial);
      }
   }

   private int spr_u232C__u2154_/* $VF was: spr⌬⅔ */(Object target) {
      for (int index = 0; index < this.spr_u203C_.size(); index++) {
         if (this.spr_u203C_.get(index) == target) return index;
      }
      return -1;
   }
}
