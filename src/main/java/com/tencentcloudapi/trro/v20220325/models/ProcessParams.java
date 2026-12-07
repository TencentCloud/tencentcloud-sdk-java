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
package com.tencentcloudapi.trro.v20220325.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProcessParams extends AbstractModel {

    /**
    * <p>标注处理模式，预留字段</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>标注档位</p>
    */
    @SerializedName("Edition")
    @Expose
    private String Edition;

    /**
    * <p>产出类型清单，取值由标注模式定义</p>
    */
    @SerializedName("OutputList")
    @Expose
    private String [] OutputList;

    /**
    * <p>通用扩展参数，json格式字符串</p>
    */
    @SerializedName("ExtraParams")
    @Expose
    private String ExtraParams;

    /**
     * Get <p>标注处理模式，预留字段</p> 
     * @return Mode <p>标注处理模式，预留字段</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>标注处理模式，预留字段</p>
     * @param Mode <p>标注处理模式，预留字段</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>标注档位</p> 
     * @return Edition <p>标注档位</p>
     */
    public String getEdition() {
        return this.Edition;
    }

    /**
     * Set <p>标注档位</p>
     * @param Edition <p>标注档位</p>
     */
    public void setEdition(String Edition) {
        this.Edition = Edition;
    }

    /**
     * Get <p>产出类型清单，取值由标注模式定义</p> 
     * @return OutputList <p>产出类型清单，取值由标注模式定义</p>
     */
    public String [] getOutputList() {
        return this.OutputList;
    }

    /**
     * Set <p>产出类型清单，取值由标注模式定义</p>
     * @param OutputList <p>产出类型清单，取值由标注模式定义</p>
     */
    public void setOutputList(String [] OutputList) {
        this.OutputList = OutputList;
    }

    /**
     * Get <p>通用扩展参数，json格式字符串</p> 
     * @return ExtraParams <p>通用扩展参数，json格式字符串</p>
     */
    public String getExtraParams() {
        return this.ExtraParams;
    }

    /**
     * Set <p>通用扩展参数，json格式字符串</p>
     * @param ExtraParams <p>通用扩展参数，json格式字符串</p>
     */
    public void setExtraParams(String ExtraParams) {
        this.ExtraParams = ExtraParams;
    }

    public ProcessParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProcessParams(ProcessParams source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Edition != null) {
            this.Edition = new String(source.Edition);
        }
        if (source.OutputList != null) {
            this.OutputList = new String[source.OutputList.length];
            for (int i = 0; i < source.OutputList.length; i++) {
                this.OutputList[i] = new String(source.OutputList[i]);
            }
        }
        if (source.ExtraParams != null) {
            this.ExtraParams = new String(source.ExtraParams);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Edition", this.Edition);
        this.setParamArraySimple(map, prefix + "OutputList.", this.OutputList);
        this.setParamSimple(map, prefix + "ExtraParams", this.ExtraParams);

    }
}

