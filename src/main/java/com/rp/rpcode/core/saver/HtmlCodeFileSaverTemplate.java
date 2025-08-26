package com.rp.rpcode.core.saver;

import cn.hutool.core.util.StrUtil;
import com.rp.rpcode.ai.model.HtmlCodeResult;
import com.rp.rpcode.exception.BusinessException;
import com.rp.rpcode.exception.ErrorCode;
import com.rp.rpcode.model.enums.CodeGenTypeEnum;

/**
 * HTML代码文件保存器
 *
 * @author rp
 */
public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult> {

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String baseDirPath) {
        // 保存 HTML 文件
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
    }

    @Override
    protected void validateInput(HtmlCodeResult result) {
        super.validateInput(result);
        // HTML 代码不能为空
        if (StrUtil.isBlank(result.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML代码内容不能为空");
        }
    }
}
