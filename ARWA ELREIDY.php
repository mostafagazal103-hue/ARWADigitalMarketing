<?php
// لو جالك طلب POST من الفورم
if ($_SERVER["REQUEST_METHOD"] == "POST") {

    // استلام البيانات من الفورم
    $name  = isset($_POST['cname']) ? htmlspecialchars($_POST['cname']) : '';
    $email = isset($_POST['cemail']) ? htmlspecialchars($_POST['cemail']) : '';
    $msg   = isset($_POST['cmsg']) ? htmlspecialchars($_POST['cmsg']) : '';

    // تحقق إن الحقول مش فاضية
    if (empty($name) || empty($email) || empty($msg)) {
        echo "❌ من فضلك املأ كل الحقول.";
        exit;
    }

    // البريد اللي هتوصلك عليه الرسائل (غيره لإيميلك)
    $to = "yourmail@example.com";

    // موضوع الرسالة
    $subject = "رسالة جديدة من موقعك - $name";

    // جسم الرسالة
    $body  = "الاسم: $name\n";
    $body .= "البريد: $email\n\n";
    $body .= "الرسالة:\n$msg\n";

    // هيدر عشان يبين أن الإيميل جاي من المستخدم
    $headers = "From: $email\r\n";
    $headers .= "Reply-To: $email\r\n";
    $headers .= "Content-Type: text/plain; charset=UTF-8\r\n";

    // إرسال الإيميل
    if (mail($to, $subject, $body, $headers)) {
        echo "✅ تم إرسال رسالتك بنجاح!";
    } else {
        echo "❌ حصل خطأ أثناء الإرسال. حاول مرة أخرى.";
    }
} else {
    echo "❌ غير مسموح بالدخول المباشر.";
}
?>