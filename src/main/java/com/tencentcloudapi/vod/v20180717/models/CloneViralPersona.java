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

public class CloneViralPersona extends AbstractModel {

    /**
    * <p>模特性别</p><p>枚举值：</p><ul><li>male： 男性。</li><li>female： 女性。</li><li>any： 任何性别。</li></ul>
    */
    @SerializedName("Gender")
    @Expose
    private String Gender;

    /**
    * <p>年龄段。</p><p>枚举值：</p><ul><li>teenager： 少年。</li><li>youth： 青年。</li><li>middle_aged： 中年。</li><li>senior： 老年。</li></ul>
    */
    @SerializedName("Age")
    @Expose
    private String Age;

    /**
    * <p>外观特征。</p><p>枚举值：</p><ul><li>caucasian： 高加索。</li><li>asian： 亚裔。</li><li>latino： 拉丁。</li><li>african： 非裔。</li><li>middle_eastern： 中东。</li></ul>
    */
    @SerializedName("Ethnicity")
    @Expose
    private String Ethnicity;

    /**
    * <p>体型。</p><p>枚举值：</p><ul><li>slim： 苗条。</li><li>standard： 标准。</li><li>athletic： 运动型。</li><li>chubby： 圆润。</li></ul>
    */
    @SerializedName("BodyType")
    @Expose
    private String BodyType;

    /**
    * <p>人物图片文件信息。</p>
    */
    @SerializedName("Images")
    @Expose
    private CloneViralInputFileInfo [] Images;

    /**
     * Get <p>模特性别</p><p>枚举值：</p><ul><li>male： 男性。</li><li>female： 女性。</li><li>any： 任何性别。</li></ul> 
     * @return Gender <p>模特性别</p><p>枚举值：</p><ul><li>male： 男性。</li><li>female： 女性。</li><li>any： 任何性别。</li></ul>
     */
    public String getGender() {
        return this.Gender;
    }

    /**
     * Set <p>模特性别</p><p>枚举值：</p><ul><li>male： 男性。</li><li>female： 女性。</li><li>any： 任何性别。</li></ul>
     * @param Gender <p>模特性别</p><p>枚举值：</p><ul><li>male： 男性。</li><li>female： 女性。</li><li>any： 任何性别。</li></ul>
     */
    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    /**
     * Get <p>年龄段。</p><p>枚举值：</p><ul><li>teenager： 少年。</li><li>youth： 青年。</li><li>middle_aged： 中年。</li><li>senior： 老年。</li></ul> 
     * @return Age <p>年龄段。</p><p>枚举值：</p><ul><li>teenager： 少年。</li><li>youth： 青年。</li><li>middle_aged： 中年。</li><li>senior： 老年。</li></ul>
     */
    public String getAge() {
        return this.Age;
    }

    /**
     * Set <p>年龄段。</p><p>枚举值：</p><ul><li>teenager： 少年。</li><li>youth： 青年。</li><li>middle_aged： 中年。</li><li>senior： 老年。</li></ul>
     * @param Age <p>年龄段。</p><p>枚举值：</p><ul><li>teenager： 少年。</li><li>youth： 青年。</li><li>middle_aged： 中年。</li><li>senior： 老年。</li></ul>
     */
    public void setAge(String Age) {
        this.Age = Age;
    }

    /**
     * Get <p>外观特征。</p><p>枚举值：</p><ul><li>caucasian： 高加索。</li><li>asian： 亚裔。</li><li>latino： 拉丁。</li><li>african： 非裔。</li><li>middle_eastern： 中东。</li></ul> 
     * @return Ethnicity <p>外观特征。</p><p>枚举值：</p><ul><li>caucasian： 高加索。</li><li>asian： 亚裔。</li><li>latino： 拉丁。</li><li>african： 非裔。</li><li>middle_eastern： 中东。</li></ul>
     */
    public String getEthnicity() {
        return this.Ethnicity;
    }

    /**
     * Set <p>外观特征。</p><p>枚举值：</p><ul><li>caucasian： 高加索。</li><li>asian： 亚裔。</li><li>latino： 拉丁。</li><li>african： 非裔。</li><li>middle_eastern： 中东。</li></ul>
     * @param Ethnicity <p>外观特征。</p><p>枚举值：</p><ul><li>caucasian： 高加索。</li><li>asian： 亚裔。</li><li>latino： 拉丁。</li><li>african： 非裔。</li><li>middle_eastern： 中东。</li></ul>
     */
    public void setEthnicity(String Ethnicity) {
        this.Ethnicity = Ethnicity;
    }

    /**
     * Get <p>体型。</p><p>枚举值：</p><ul><li>slim： 苗条。</li><li>standard： 标准。</li><li>athletic： 运动型。</li><li>chubby： 圆润。</li></ul> 
     * @return BodyType <p>体型。</p><p>枚举值：</p><ul><li>slim： 苗条。</li><li>standard： 标准。</li><li>athletic： 运动型。</li><li>chubby： 圆润。</li></ul>
     */
    public String getBodyType() {
        return this.BodyType;
    }

    /**
     * Set <p>体型。</p><p>枚举值：</p><ul><li>slim： 苗条。</li><li>standard： 标准。</li><li>athletic： 运动型。</li><li>chubby： 圆润。</li></ul>
     * @param BodyType <p>体型。</p><p>枚举值：</p><ul><li>slim： 苗条。</li><li>standard： 标准。</li><li>athletic： 运动型。</li><li>chubby： 圆润。</li></ul>
     */
    public void setBodyType(String BodyType) {
        this.BodyType = BodyType;
    }

    /**
     * Get <p>人物图片文件信息。</p> 
     * @return Images <p>人物图片文件信息。</p>
     */
    public CloneViralInputFileInfo [] getImages() {
        return this.Images;
    }

    /**
     * Set <p>人物图片文件信息。</p>
     * @param Images <p>人物图片文件信息。</p>
     */
    public void setImages(CloneViralInputFileInfo [] Images) {
        this.Images = Images;
    }

    public CloneViralPersona() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloneViralPersona(CloneViralPersona source) {
        if (source.Gender != null) {
            this.Gender = new String(source.Gender);
        }
        if (source.Age != null) {
            this.Age = new String(source.Age);
        }
        if (source.Ethnicity != null) {
            this.Ethnicity = new String(source.Ethnicity);
        }
        if (source.BodyType != null) {
            this.BodyType = new String(source.BodyType);
        }
        if (source.Images != null) {
            this.Images = new CloneViralInputFileInfo[source.Images.length];
            for (int i = 0; i < source.Images.length; i++) {
                this.Images[i] = new CloneViralInputFileInfo(source.Images[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Gender", this.Gender);
        this.setParamSimple(map, prefix + "Age", this.Age);
        this.setParamSimple(map, prefix + "Ethnicity", this.Ethnicity);
        this.setParamSimple(map, prefix + "BodyType", this.BodyType);
        this.setParamArrayObj(map, prefix + "Images.", this.Images);

    }
}

