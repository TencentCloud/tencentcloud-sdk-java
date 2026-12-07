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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CloneViralContent extends AbstractModel {

    /**
    * <p>自定义提示词，对生成视频的要求。</p>
    */
    @SerializedName("UserPrompt")
    @Expose
    private String UserPrompt;

    /**
    * <p>生成视频的目标语言。</p><p>枚举值：</p><ul><li>zh： 中文。</li><li>en： 英文。</li><li>ja： 日文。</li><li>ko： 韩文。</li><li>es： 西班牙文。</li><li>pt： 葡萄牙文。</li><li>instrumental： 纯音乐无口播。</li></ul><p>默认值：不指定。</p>
    */
    @SerializedName("Language")
    @Expose
    private String Language;

    /**
    * <p>目标市场。</p><p>枚举值：</p><ul><li>north_america： 北美。</li><li>europe： 欧洲。</li><li>china： 中国。</li><li>japan： 日本。</li><li>korea： 韩国。</li><li>sea： 东南亚。</li><li>brazil： 巴西。</li></ul><p>默认值：不指定。</p>
    */
    @SerializedName("Market")
    @Expose
    private String Market;

    /**
    * <p>裂变程度。</p><p>枚举值：</p><ul><li>exact： 精准1:1复刻。</li><li>low： 低。</li><li>medium： 中等。</li><li>high： 高。</li></ul>
    */
    @SerializedName("FissionLevel")
    @Expose
    private String FissionLevel;

    /**
     * Get <p>自定义提示词，对生成视频的要求。</p> 
     * @return UserPrompt <p>自定义提示词，对生成视频的要求。</p>
     */
    public String getUserPrompt() {
        return this.UserPrompt;
    }

    /**
     * Set <p>自定义提示词，对生成视频的要求。</p>
     * @param UserPrompt <p>自定义提示词，对生成视频的要求。</p>
     */
    public void setUserPrompt(String UserPrompt) {
        this.UserPrompt = UserPrompt;
    }

    /**
     * Get <p>生成视频的目标语言。</p><p>枚举值：</p><ul><li>zh： 中文。</li><li>en： 英文。</li><li>ja： 日文。</li><li>ko： 韩文。</li><li>es： 西班牙文。</li><li>pt： 葡萄牙文。</li><li>instrumental： 纯音乐无口播。</li></ul><p>默认值：不指定。</p> 
     * @return Language <p>生成视频的目标语言。</p><p>枚举值：</p><ul><li>zh： 中文。</li><li>en： 英文。</li><li>ja： 日文。</li><li>ko： 韩文。</li><li>es： 西班牙文。</li><li>pt： 葡萄牙文。</li><li>instrumental： 纯音乐无口播。</li></ul><p>默认值：不指定。</p>
     */
    public String getLanguage() {
        return this.Language;
    }

    /**
     * Set <p>生成视频的目标语言。</p><p>枚举值：</p><ul><li>zh： 中文。</li><li>en： 英文。</li><li>ja： 日文。</li><li>ko： 韩文。</li><li>es： 西班牙文。</li><li>pt： 葡萄牙文。</li><li>instrumental： 纯音乐无口播。</li></ul><p>默认值：不指定。</p>
     * @param Language <p>生成视频的目标语言。</p><p>枚举值：</p><ul><li>zh： 中文。</li><li>en： 英文。</li><li>ja： 日文。</li><li>ko： 韩文。</li><li>es： 西班牙文。</li><li>pt： 葡萄牙文。</li><li>instrumental： 纯音乐无口播。</li></ul><p>默认值：不指定。</p>
     */
    public void setLanguage(String Language) {
        this.Language = Language;
    }

    /**
     * Get <p>目标市场。</p><p>枚举值：</p><ul><li>north_america： 北美。</li><li>europe： 欧洲。</li><li>china： 中国。</li><li>japan： 日本。</li><li>korea： 韩国。</li><li>sea： 东南亚。</li><li>brazil： 巴西。</li></ul><p>默认值：不指定。</p> 
     * @return Market <p>目标市场。</p><p>枚举值：</p><ul><li>north_america： 北美。</li><li>europe： 欧洲。</li><li>china： 中国。</li><li>japan： 日本。</li><li>korea： 韩国。</li><li>sea： 东南亚。</li><li>brazil： 巴西。</li></ul><p>默认值：不指定。</p>
     */
    public String getMarket() {
        return this.Market;
    }

    /**
     * Set <p>目标市场。</p><p>枚举值：</p><ul><li>north_america： 北美。</li><li>europe： 欧洲。</li><li>china： 中国。</li><li>japan： 日本。</li><li>korea： 韩国。</li><li>sea： 东南亚。</li><li>brazil： 巴西。</li></ul><p>默认值：不指定。</p>
     * @param Market <p>目标市场。</p><p>枚举值：</p><ul><li>north_america： 北美。</li><li>europe： 欧洲。</li><li>china： 中国。</li><li>japan： 日本。</li><li>korea： 韩国。</li><li>sea： 东南亚。</li><li>brazil： 巴西。</li></ul><p>默认值：不指定。</p>
     */
    public void setMarket(String Market) {
        this.Market = Market;
    }

    /**
     * Get <p>裂变程度。</p><p>枚举值：</p><ul><li>exact： 精准1:1复刻。</li><li>low： 低。</li><li>medium： 中等。</li><li>high： 高。</li></ul> 
     * @return FissionLevel <p>裂变程度。</p><p>枚举值：</p><ul><li>exact： 精准1:1复刻。</li><li>low： 低。</li><li>medium： 中等。</li><li>high： 高。</li></ul>
     */
    public String getFissionLevel() {
        return this.FissionLevel;
    }

    /**
     * Set <p>裂变程度。</p><p>枚举值：</p><ul><li>exact： 精准1:1复刻。</li><li>low： 低。</li><li>medium： 中等。</li><li>high： 高。</li></ul>
     * @param FissionLevel <p>裂变程度。</p><p>枚举值：</p><ul><li>exact： 精准1:1复刻。</li><li>low： 低。</li><li>medium： 中等。</li><li>high： 高。</li></ul>
     */
    public void setFissionLevel(String FissionLevel) {
        this.FissionLevel = FissionLevel;
    }

    public CloneViralContent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloneViralContent(CloneViralContent source) {
        if (source.UserPrompt != null) {
            this.UserPrompt = new String(source.UserPrompt);
        }
        if (source.Language != null) {
            this.Language = new String(source.Language);
        }
        if (source.Market != null) {
            this.Market = new String(source.Market);
        }
        if (source.FissionLevel != null) {
            this.FissionLevel = new String(source.FissionLevel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserPrompt", this.UserPrompt);
        this.setParamSimple(map, prefix + "Language", this.Language);
        this.setParamSimple(map, prefix + "Market", this.Market);
        this.setParamSimple(map, prefix + "FissionLevel", this.FissionLevel);

    }
}

