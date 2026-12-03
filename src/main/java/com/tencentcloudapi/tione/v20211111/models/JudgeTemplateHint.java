/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class JudgeTemplateHint extends AbstractModel {

    /**
    * 提示字段
    */
    @SerializedName("Hint")
    @Expose
    private String Hint;

    /**
    * 提示描述
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get 提示字段 
     * @return Hint 提示字段
     */
    public String getHint() {
        return this.Hint;
    }

    /**
     * Set 提示字段
     * @param Hint 提示字段
     */
    public void setHint(String Hint) {
        this.Hint = Hint;
    }

    /**
     * Get 提示描述 
     * @return Description 提示描述
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 提示描述
     * @param Description 提示描述
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public JudgeTemplateHint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgeTemplateHint(JudgeTemplateHint source) {
        if (source.Hint != null) {
            this.Hint = new String(source.Hint);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Hint", this.Hint);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

