package com.spire.presentation.packages;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;

@sprtea
public interface sprfu extends Library {
   sprfu spr_u2031_ = sprjkn.spr_u253A__u2506_/* $VF was: spr┺┆ */();

   Pointer hb_buffer_create();

   int hb_buffer_get_direction(Pointer pointer);

   void hb_buffer_guess_segment_properties(Pointer pointer);

   Pointer hb_buffer_reference(Pointer pointer);

   void hb_font_get_glyph_advance_for_direction(Pointer pointer, int i, int j, IntByReference intbyreference, IntByReference intbyreference1);

   boolean hb_shape_full(Pointer pointer, Pointer pointer1, Pointer pointer2, int i, Pointer pointer3);

   void hb_buffer_set_flags(Pointer pointer, int i);

   void hb_ot_font_set_funcs(Pointer pointer);

   Pointer hb_blob_get_data(Pointer pointer, IntByReference intbyreference);

   void hb_face_destroy(Pointer pointer);

   boolean hb_ot_metrics_get_position(Pointer pointer, int i, IntByReference intbyreference);

   void hb_face_set_glyph_count(Pointer pointer, int i);

   void hb_feature_to_string(Pointer pointer, byte[] abyte, int i);

   boolean hb_blob_is_immutable(Pointer pointer);

   void hb_blob_destroy(Pointer pointer);

   sprjqn hb_script_from_string(String s, int i);

   Pointer hb_face_reference(Pointer pointer);

   Pointer hb_font_create(Pointer pointer);

   int hb_buffer_get_flags(Pointer pointer);

   int hb_face_get_glyph_count(Pointer pointer);

   int hb_buffer_get_content_type(Pointer pointer);

   Pointer hb_blob_create_from_file(String s);

   boolean hb_font_get_glyph_h_origin(Pointer pointer, int i, IntByReference intbyreference, IntByReference intbyreference1);

   int hb_buffer_get_cluster_level(Pointer pointer);

   int hb_glyph_info_get_glyph_flags(Pointer pointer);

   Pointer hb_blob_reference(Pointer pointer);

   void hb_buffer_set_direction(Pointer pointer, int i);

   void hb_buffer_add_utf16(Pointer pointer, char[] achar, int i, int j, int k);

   int hb_buffer_get_length(Pointer pointer);

   int hb_ot_metrics_get_x_variation(Pointer pointer, int i);

   int hb_ot_metrics_get_y_variation(Pointer pointer, int i);

   void hb_buffer_set_content_type(Pointer pointer, int i);

   void hb_font_destroy(Pointer pointer);

   void hb_buffer_set_length(Pointer pointer, int i);

   Pointer hb_face_create(Pointer pointer, int i);

   void hb_buffer_reset(Pointer pointer);

   int hb_script_get_horizontal_direction(sprmjn sprmjn);

   boolean hb_font_get_glyph_v_origin(Pointer pointer, int i, IntByReference intbyreference, IntByReference intbyreference1);

   int hb_font_get_glyph_h_advance(Pointer pointer, int i);

   boolean hb_font_get_h_extents(Pointer pointer, spryon spryon);

   void hb_buffer_set_cluster_level(Pointer pointer, int i);

   void hb_blob_make_immutable(Pointer pointer);

   void hb_face_set_upem(Pointer pointer, int i);

   Pointer hb_buffer_get_glyph_infos(Pointer pointer, IntByReference intbyreference);

   int hb_face_get_upem(Pointer pointer);

   int hb_buffer_get_script(Pointer pointer);

   boolean hb_font_get_glyph_contour_point_for_origin(Pointer pointer, int i, int j, int k, IntByReference intbyreference, IntByReference intbyreference1);

   Pointer hb_buffer_get_glyph_positions(Pointer pointer, IntByReference intbyreference);

   Pointer hb_font_create_sub_font(Pointer pointer);

   float hb_ot_metrics_get_variation(Pointer pointer, int i);

   void hb_buffer_destroy(Pointer pointer);

   void hb_buffer_set_script(Pointer pointer, int i);

   Pointer hb_font_reference(Pointer pointer);
}
