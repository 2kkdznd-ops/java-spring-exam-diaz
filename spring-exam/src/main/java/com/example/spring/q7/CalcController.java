package com.example.spring.q7;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Q7. パラメータ<code>left</code>と<code>right</code>が数値でない場合に、
 * 入力画面にエラーメッセージを表示させるように修正しなさい。
 *
 * (エラーメッセージの例)
 * 
 * <pre>
 * ・左のテキストボックスには数値を入力してください。
 * ・右のテキストボックスには数値を入力してください。
 * </pre>
 */
@Controller
public class CalcController {

    @ModelAttribute
    public CalcForm setUpForm() {
        return new CalcForm();
    }

    @GetMapping(value = "/q7")
    public String gotoq7(Model model) {
        return "7/calc";
    }

    @PostMapping(value = "/add")
    public String create(CalcForm form,
            RedirectAttributes redirectAttributes,
            Model model) {

        Integer calcresult = Integer.parseInt(form.getRight()) + Integer.parseInt(form.getLeft());
        model.addAttribute("result", calcresult);

        return "7/calc";
    }
}
