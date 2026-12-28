use jni::objects::{JObject, JString};
use jni::sys;
use jni::JNIEnv;

/// Эхо от Rust-ядра: возвращает строку с количеством символов входа.
/// Ошибки JNI не падают: возвращается null.
#[no_mangle]
pub unsafe extern "system" fn Java_com_example_rustui_MainActivity_nativeEcho(
    mut env: JNIEnv,
    _this: JObject,
    input: JString,
) -> sys::jstring {
    let text = match env.get_string(&input) {
        Ok(s) => s.to_string_lossy().into_owned(),
        Err(_) => return std::ptr::null_mut(),
    };
    let output = format!("Rust: {} (символов: {})", text, text.chars().count());
    match env.new_string(output) {
        Ok(s) => s.into_raw(),
        Err(_) => std::ptr::null_mut(),
    }
}
