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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SubmitHunyuan3DTaskRequest extends AbstractModel {

    /**
    * <p>指定模型特定版本号。默认使用系统当前所支持的3.1稳定版本</p><p>枚举值：</p><ul><li>3.1： 混元v3.1</li><li>3.6： 混元v3.6</li></ul>
    */
    @SerializedName("ModelVersion")
    @Expose
    private String ModelVersion;

    /**
    * <p>文生 3D 的提示词</p><p>入参限制：最长 1024 utf-8 字符</p>
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * <p>图生 3D 的图片 URL（http/https）</p>
    */
    @SerializedName("ImageUrl")
    @Expose
    private String ImageUrl;

    /**
    * <p>多视角图生 3D，至少 2 张，且必须包含 front 视角</p>
    */
    @SerializedName("MultiViewImages")
    @Expose
    private ViewImage [] MultiViewImages;

    /**
    * <p>生成类型</p><p>枚举值：</p><ul><li>Normal： 生成完整 3D 资产（几何 + 纹理）</li><li>Geometry： 只生成几何体（无纹理，输出速度更快）</li><li>Texture： 只生成纹理（需要传 MeshUrl）</li></ul><p>默认值：Normal</p>
    */
    @SerializedName("GenerateType")
    @Expose
    private String GenerateType;

    /**
    * <p>已有 3D 模型的 URL（仅支持 .glb / .obj）。传了 MeshUrl → 强制 GenerateType=Texture（贴纹理场景）</p>
    */
    @SerializedName("MeshUrl")
    @Expose
    private String MeshUrl;

    /**
    * <p>是否输出 PBR 材质</p><p>默认值：false</p>
    */
    @SerializedName("EnablePBR")
    @Expose
    private Boolean EnablePBR;

    /**
    * <p>面片数，范围 [3000, 1500000]。仅 Normal / Geometry 分支生效, 范围[1500001，2000000]区间仅3.6版本有效</p><p>取值范围：[3000, 2000000]</p><p>默认值：500000</p>
    */
    @SerializedName("FaceCount")
    @Expose
    private Long FaceCount;

    /**
    * <p>是否保留 UV 展开</p><p>默认值：false</p>
    */
    @SerializedName("KeepUV")
    @Expose
    private Boolean KeepUV;

    /**
    * <p>除默认返回的 obj + glb 外，附加输出的一种格式。当前仅支持 FBX</p>
    */
    @SerializedName("ResultFormat")
    @Expose
    private String ResultFormat;

    /**
    * <p>随机种子，同一 Seed 输入下结果可复现</p>
    */
    @SerializedName("Seed")
    @Expose
    private Long Seed;

    /**
    * <p>风格控制词</p>
    */
    @SerializedName("Style")
    @Expose
    private String Style;

    /**
    * <p>是否按 FaceCount 强制生成。false 时模型按几何误差调整面数</p><p>仅 3.6 的 gen / geometry 模型支持；3.1 或 texture 传入会报错</p><p>默认值：false</p>
    */
    @SerializedName("FaceStrictMode")
    @Expose
    private Boolean FaceStrictMode;

    /**
    * <p>纹理贴图偏好：true 优先减少接缝，false 优先保留细节</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
    */
    @SerializedName("SeamLess")
    @Expose
    private Boolean SeamLess;

    /**
    * <p>纹理贴图分辨率</p><p>枚举值：</p><ul><li>2k： 2K</li><li>4k： 4K</li><li>8k： 8K</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：4k</p>
    */
    @SerializedName("TexRes")
    @Expose
    private String TexRes;

    /**
    * <p>纹理贴图格式</p><p>枚举值：</p><ul><li>png： PNG</li><li>jpeg： JPEG</li><li>jpg： JPG</li><li>webp： WebP</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：jpeg</p>
    */
    @SerializedName("TexFmt")
    @Expose
    private String TexFmt;

    /**
    * <p>是否将输入图中的光照效果烘焙到贴图。开启后贴图保留原图光影；关闭时去除光照，生成固有色贴图</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
    */
    @SerializedName("BakeLighting")
    @Expose
    private Boolean BakeLighting;

    /**
    * <p>AO（环境光遮蔽）强度</p><p>取值范围：[0, 1]</p><p>仅 3.6 的 views2gen（Normal）与 views2texture 支持；其他模型传入会报错，Geometry 传入后忽略</p><p>默认值：0</p>
    */
    @SerializedName("AoStrength")
    @Expose
    private Float AoStrength;

    /**
    * <p>是否额外输出 RMA 贴图</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p><p>默认值：false</p>
    */
    @SerializedName("AddRma")
    @Expose
    private Boolean AddRma;

    /**
    * <p>业务自定义水印内容，生成在图片右下角。去除换行与空格后最多 16 个字符</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p>
    */
    @SerializedName("Footnote")
    @Expose
    private String Footnote;

    /**
    * <p>客户自己申请创建的COS存储桶</p>
    */
    @SerializedName("StoreCosParam")
    @Expose
    private AigcStoreCosParam StoreCosParam;

    /**
     * Get <p>指定模型特定版本号。默认使用系统当前所支持的3.1稳定版本</p><p>枚举值：</p><ul><li>3.1： 混元v3.1</li><li>3.6： 混元v3.6</li></ul> 
     * @return ModelVersion <p>指定模型特定版本号。默认使用系统当前所支持的3.1稳定版本</p><p>枚举值：</p><ul><li>3.1： 混元v3.1</li><li>3.6： 混元v3.6</li></ul>
     */
    public String getModelVersion() {
        return this.ModelVersion;
    }

    /**
     * Set <p>指定模型特定版本号。默认使用系统当前所支持的3.1稳定版本</p><p>枚举值：</p><ul><li>3.1： 混元v3.1</li><li>3.6： 混元v3.6</li></ul>
     * @param ModelVersion <p>指定模型特定版本号。默认使用系统当前所支持的3.1稳定版本</p><p>枚举值：</p><ul><li>3.1： 混元v3.1</li><li>3.6： 混元v3.6</li></ul>
     */
    public void setModelVersion(String ModelVersion) {
        this.ModelVersion = ModelVersion;
    }

    /**
     * Get <p>文生 3D 的提示词</p><p>入参限制：最长 1024 utf-8 字符</p> 
     * @return Prompt <p>文生 3D 的提示词</p><p>入参限制：最长 1024 utf-8 字符</p>
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set <p>文生 3D 的提示词</p><p>入参限制：最长 1024 utf-8 字符</p>
     * @param Prompt <p>文生 3D 的提示词</p><p>入参限制：最长 1024 utf-8 字符</p>
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get <p>图生 3D 的图片 URL（http/https）</p> 
     * @return ImageUrl <p>图生 3D 的图片 URL（http/https）</p>
     */
    public String getImageUrl() {
        return this.ImageUrl;
    }

    /**
     * Set <p>图生 3D 的图片 URL（http/https）</p>
     * @param ImageUrl <p>图生 3D 的图片 URL（http/https）</p>
     */
    public void setImageUrl(String ImageUrl) {
        this.ImageUrl = ImageUrl;
    }

    /**
     * Get <p>多视角图生 3D，至少 2 张，且必须包含 front 视角</p> 
     * @return MultiViewImages <p>多视角图生 3D，至少 2 张，且必须包含 front 视角</p>
     */
    public ViewImage [] getMultiViewImages() {
        return this.MultiViewImages;
    }

    /**
     * Set <p>多视角图生 3D，至少 2 张，且必须包含 front 视角</p>
     * @param MultiViewImages <p>多视角图生 3D，至少 2 张，且必须包含 front 视角</p>
     */
    public void setMultiViewImages(ViewImage [] MultiViewImages) {
        this.MultiViewImages = MultiViewImages;
    }

    /**
     * Get <p>生成类型</p><p>枚举值：</p><ul><li>Normal： 生成完整 3D 资产（几何 + 纹理）</li><li>Geometry： 只生成几何体（无纹理，输出速度更快）</li><li>Texture： 只生成纹理（需要传 MeshUrl）</li></ul><p>默认值：Normal</p> 
     * @return GenerateType <p>生成类型</p><p>枚举值：</p><ul><li>Normal： 生成完整 3D 资产（几何 + 纹理）</li><li>Geometry： 只生成几何体（无纹理，输出速度更快）</li><li>Texture： 只生成纹理（需要传 MeshUrl）</li></ul><p>默认值：Normal</p>
     */
    public String getGenerateType() {
        return this.GenerateType;
    }

    /**
     * Set <p>生成类型</p><p>枚举值：</p><ul><li>Normal： 生成完整 3D 资产（几何 + 纹理）</li><li>Geometry： 只生成几何体（无纹理，输出速度更快）</li><li>Texture： 只生成纹理（需要传 MeshUrl）</li></ul><p>默认值：Normal</p>
     * @param GenerateType <p>生成类型</p><p>枚举值：</p><ul><li>Normal： 生成完整 3D 资产（几何 + 纹理）</li><li>Geometry： 只生成几何体（无纹理，输出速度更快）</li><li>Texture： 只生成纹理（需要传 MeshUrl）</li></ul><p>默认值：Normal</p>
     */
    public void setGenerateType(String GenerateType) {
        this.GenerateType = GenerateType;
    }

    /**
     * Get <p>已有 3D 模型的 URL（仅支持 .glb / .obj）。传了 MeshUrl → 强制 GenerateType=Texture（贴纹理场景）</p> 
     * @return MeshUrl <p>已有 3D 模型的 URL（仅支持 .glb / .obj）。传了 MeshUrl → 强制 GenerateType=Texture（贴纹理场景）</p>
     */
    public String getMeshUrl() {
        return this.MeshUrl;
    }

    /**
     * Set <p>已有 3D 模型的 URL（仅支持 .glb / .obj）。传了 MeshUrl → 强制 GenerateType=Texture（贴纹理场景）</p>
     * @param MeshUrl <p>已有 3D 模型的 URL（仅支持 .glb / .obj）。传了 MeshUrl → 强制 GenerateType=Texture（贴纹理场景）</p>
     */
    public void setMeshUrl(String MeshUrl) {
        this.MeshUrl = MeshUrl;
    }

    /**
     * Get <p>是否输出 PBR 材质</p><p>默认值：false</p> 
     * @return EnablePBR <p>是否输出 PBR 材质</p><p>默认值：false</p>
     */
    public Boolean getEnablePBR() {
        return this.EnablePBR;
    }

    /**
     * Set <p>是否输出 PBR 材质</p><p>默认值：false</p>
     * @param EnablePBR <p>是否输出 PBR 材质</p><p>默认值：false</p>
     */
    public void setEnablePBR(Boolean EnablePBR) {
        this.EnablePBR = EnablePBR;
    }

    /**
     * Get <p>面片数，范围 [3000, 1500000]。仅 Normal / Geometry 分支生效, 范围[1500001，2000000]区间仅3.6版本有效</p><p>取值范围：[3000, 2000000]</p><p>默认值：500000</p> 
     * @return FaceCount <p>面片数，范围 [3000, 1500000]。仅 Normal / Geometry 分支生效, 范围[1500001，2000000]区间仅3.6版本有效</p><p>取值范围：[3000, 2000000]</p><p>默认值：500000</p>
     */
    public Long getFaceCount() {
        return this.FaceCount;
    }

    /**
     * Set <p>面片数，范围 [3000, 1500000]。仅 Normal / Geometry 分支生效, 范围[1500001，2000000]区间仅3.6版本有效</p><p>取值范围：[3000, 2000000]</p><p>默认值：500000</p>
     * @param FaceCount <p>面片数，范围 [3000, 1500000]。仅 Normal / Geometry 分支生效, 范围[1500001，2000000]区间仅3.6版本有效</p><p>取值范围：[3000, 2000000]</p><p>默认值：500000</p>
     */
    public void setFaceCount(Long FaceCount) {
        this.FaceCount = FaceCount;
    }

    /**
     * Get <p>是否保留 UV 展开</p><p>默认值：false</p> 
     * @return KeepUV <p>是否保留 UV 展开</p><p>默认值：false</p>
     */
    public Boolean getKeepUV() {
        return this.KeepUV;
    }

    /**
     * Set <p>是否保留 UV 展开</p><p>默认值：false</p>
     * @param KeepUV <p>是否保留 UV 展开</p><p>默认值：false</p>
     */
    public void setKeepUV(Boolean KeepUV) {
        this.KeepUV = KeepUV;
    }

    /**
     * Get <p>除默认返回的 obj + glb 外，附加输出的一种格式。当前仅支持 FBX</p> 
     * @return ResultFormat <p>除默认返回的 obj + glb 外，附加输出的一种格式。当前仅支持 FBX</p>
     */
    public String getResultFormat() {
        return this.ResultFormat;
    }

    /**
     * Set <p>除默认返回的 obj + glb 外，附加输出的一种格式。当前仅支持 FBX</p>
     * @param ResultFormat <p>除默认返回的 obj + glb 外，附加输出的一种格式。当前仅支持 FBX</p>
     */
    public void setResultFormat(String ResultFormat) {
        this.ResultFormat = ResultFormat;
    }

    /**
     * Get <p>随机种子，同一 Seed 输入下结果可复现</p> 
     * @return Seed <p>随机种子，同一 Seed 输入下结果可复现</p>
     */
    public Long getSeed() {
        return this.Seed;
    }

    /**
     * Set <p>随机种子，同一 Seed 输入下结果可复现</p>
     * @param Seed <p>随机种子，同一 Seed 输入下结果可复现</p>
     */
    public void setSeed(Long Seed) {
        this.Seed = Seed;
    }

    /**
     * Get <p>风格控制词</p> 
     * @return Style <p>风格控制词</p>
     */
    public String getStyle() {
        return this.Style;
    }

    /**
     * Set <p>风格控制词</p>
     * @param Style <p>风格控制词</p>
     */
    public void setStyle(String Style) {
        this.Style = Style;
    }

    /**
     * Get <p>是否按 FaceCount 强制生成。false 时模型按几何误差调整面数</p><p>仅 3.6 的 gen / geometry 模型支持；3.1 或 texture 传入会报错</p><p>默认值：false</p> 
     * @return FaceStrictMode <p>是否按 FaceCount 强制生成。false 时模型按几何误差调整面数</p><p>仅 3.6 的 gen / geometry 模型支持；3.1 或 texture 传入会报错</p><p>默认值：false</p>
     */
    public Boolean getFaceStrictMode() {
        return this.FaceStrictMode;
    }

    /**
     * Set <p>是否按 FaceCount 强制生成。false 时模型按几何误差调整面数</p><p>仅 3.6 的 gen / geometry 模型支持；3.1 或 texture 传入会报错</p><p>默认值：false</p>
     * @param FaceStrictMode <p>是否按 FaceCount 强制生成。false 时模型按几何误差调整面数</p><p>仅 3.6 的 gen / geometry 模型支持；3.1 或 texture 传入会报错</p><p>默认值：false</p>
     */
    public void setFaceStrictMode(Boolean FaceStrictMode) {
        this.FaceStrictMode = FaceStrictMode;
    }

    /**
     * Get <p>纹理贴图偏好：true 优先减少接缝，false 优先保留细节</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p> 
     * @return SeamLess <p>纹理贴图偏好：true 优先减少接缝，false 优先保留细节</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     */
    public Boolean getSeamLess() {
        return this.SeamLess;
    }

    /**
     * Set <p>纹理贴图偏好：true 优先减少接缝，false 优先保留细节</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     * @param SeamLess <p>纹理贴图偏好：true 优先减少接缝，false 优先保留细节</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     */
    public void setSeamLess(Boolean SeamLess) {
        this.SeamLess = SeamLess;
    }

    /**
     * Get <p>纹理贴图分辨率</p><p>枚举值：</p><ul><li>2k： 2K</li><li>4k： 4K</li><li>8k： 8K</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：4k</p> 
     * @return TexRes <p>纹理贴图分辨率</p><p>枚举值：</p><ul><li>2k： 2K</li><li>4k： 4K</li><li>8k： 8K</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：4k</p>
     */
    public String getTexRes() {
        return this.TexRes;
    }

    /**
     * Set <p>纹理贴图分辨率</p><p>枚举值：</p><ul><li>2k： 2K</li><li>4k： 4K</li><li>8k： 8K</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：4k</p>
     * @param TexRes <p>纹理贴图分辨率</p><p>枚举值：</p><ul><li>2k： 2K</li><li>4k： 4K</li><li>8k： 8K</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：4k</p>
     */
    public void setTexRes(String TexRes) {
        this.TexRes = TexRes;
    }

    /**
     * Get <p>纹理贴图格式</p><p>枚举值：</p><ul><li>png： PNG</li><li>jpeg： JPEG</li><li>jpg： JPG</li><li>webp： WebP</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：jpeg</p> 
     * @return TexFmt <p>纹理贴图格式</p><p>枚举值：</p><ul><li>png： PNG</li><li>jpeg： JPEG</li><li>jpg： JPG</li><li>webp： WebP</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：jpeg</p>
     */
    public String getTexFmt() {
        return this.TexFmt;
    }

    /**
     * Set <p>纹理贴图格式</p><p>枚举值：</p><ul><li>png： PNG</li><li>jpeg： JPEG</li><li>jpg： JPG</li><li>webp： WebP</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：jpeg</p>
     * @param TexFmt <p>纹理贴图格式</p><p>枚举值：</p><ul><li>png： PNG</li><li>jpeg： JPEG</li><li>jpg： JPG</li><li>webp： WebP</li></ul><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：jpeg</p>
     */
    public void setTexFmt(String TexFmt) {
        this.TexFmt = TexFmt;
    }

    /**
     * Get <p>是否将输入图中的光照效果烘焙到贴图。开启后贴图保留原图光影；关闭时去除光照，生成固有色贴图</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p> 
     * @return BakeLighting <p>是否将输入图中的光照效果烘焙到贴图。开启后贴图保留原图光影；关闭时去除光照，生成固有色贴图</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     */
    public Boolean getBakeLighting() {
        return this.BakeLighting;
    }

    /**
     * Set <p>是否将输入图中的光照效果烘焙到贴图。开启后贴图保留原图光影；关闭时去除光照，生成固有色贴图</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     * @param BakeLighting <p>是否将输入图中的光照效果烘焙到贴图。开启后贴图保留原图光影；关闭时去除光照，生成固有色贴图</p><p>仅 3.6 的 gen / texture 模型支持；3.1 传入会报错，Geometry 传入后忽略</p><p>默认值：false</p>
     */
    public void setBakeLighting(Boolean BakeLighting) {
        this.BakeLighting = BakeLighting;
    }

    /**
     * Get <p>AO（环境光遮蔽）强度</p><p>取值范围：[0, 1]</p><p>仅 3.6 的 views2gen（Normal）与 views2texture 支持；其他模型传入会报错，Geometry 传入后忽略</p><p>默认值：0</p> 
     * @return AoStrength <p>AO（环境光遮蔽）强度</p><p>取值范围：[0, 1]</p><p>仅 3.6 的 views2gen（Normal）与 views2texture 支持；其他模型传入会报错，Geometry 传入后忽略</p><p>默认值：0</p>
     */
    public Float getAoStrength() {
        return this.AoStrength;
    }

    /**
     * Set <p>AO（环境光遮蔽）强度</p><p>取值范围：[0, 1]</p><p>仅 3.6 的 views2gen（Normal）与 views2texture 支持；其他模型传入会报错，Geometry 传入后忽略</p><p>默认值：0</p>
     * @param AoStrength <p>AO（环境光遮蔽）强度</p><p>取值范围：[0, 1]</p><p>仅 3.6 的 views2gen（Normal）与 views2texture 支持；其他模型传入会报错，Geometry 传入后忽略</p><p>默认值：0</p>
     */
    public void setAoStrength(Float AoStrength) {
        this.AoStrength = AoStrength;
    }

    /**
     * Get <p>是否额外输出 RMA 贴图</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p><p>默认值：false</p> 
     * @return AddRma <p>是否额外输出 RMA 贴图</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p><p>默认值：false</p>
     */
    public Boolean getAddRma() {
        return this.AddRma;
    }

    /**
     * Set <p>是否额外输出 RMA 贴图</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p><p>默认值：false</p>
     * @param AddRma <p>是否额外输出 RMA 贴图</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p><p>默认值：false</p>
     */
    public void setAddRma(Boolean AddRma) {
        this.AddRma = AddRma;
    }

    /**
     * Get <p>业务自定义水印内容，生成在图片右下角。去除换行与空格后最多 16 个字符</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p> 
     * @return Footnote <p>业务自定义水印内容，生成在图片右下角。去除换行与空格后最多 16 个字符</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p>
     */
    public String getFootnote() {
        return this.Footnote;
    }

    /**
     * Set <p>业务自定义水印内容，生成在图片右下角。去除换行与空格后最多 16 个字符</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p>
     * @param Footnote <p>业务自定义水印内容，生成在图片右下角。去除换行与空格后最多 16 个字符</p><p>仅 3.6 的 image2texture / views2texture 支持；其他模型传入会报错</p>
     */
    public void setFootnote(String Footnote) {
        this.Footnote = Footnote;
    }

    /**
     * Get <p>客户自己申请创建的COS存储桶</p> 
     * @return StoreCosParam <p>客户自己申请创建的COS存储桶</p>
     */
    public AigcStoreCosParam getStoreCosParam() {
        return this.StoreCosParam;
    }

    /**
     * Set <p>客户自己申请创建的COS存储桶</p>
     * @param StoreCosParam <p>客户自己申请创建的COS存储桶</p>
     */
    public void setStoreCosParam(AigcStoreCosParam StoreCosParam) {
        this.StoreCosParam = StoreCosParam;
    }

    public SubmitHunyuan3DTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubmitHunyuan3DTaskRequest(SubmitHunyuan3DTaskRequest source) {
        if (source.ModelVersion != null) {
            this.ModelVersion = new String(source.ModelVersion);
        }
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.ImageUrl != null) {
            this.ImageUrl = new String(source.ImageUrl);
        }
        if (source.MultiViewImages != null) {
            this.MultiViewImages = new ViewImage[source.MultiViewImages.length];
            for (int i = 0; i < source.MultiViewImages.length; i++) {
                this.MultiViewImages[i] = new ViewImage(source.MultiViewImages[i]);
            }
        }
        if (source.GenerateType != null) {
            this.GenerateType = new String(source.GenerateType);
        }
        if (source.MeshUrl != null) {
            this.MeshUrl = new String(source.MeshUrl);
        }
        if (source.EnablePBR != null) {
            this.EnablePBR = new Boolean(source.EnablePBR);
        }
        if (source.FaceCount != null) {
            this.FaceCount = new Long(source.FaceCount);
        }
        if (source.KeepUV != null) {
            this.KeepUV = new Boolean(source.KeepUV);
        }
        if (source.ResultFormat != null) {
            this.ResultFormat = new String(source.ResultFormat);
        }
        if (source.Seed != null) {
            this.Seed = new Long(source.Seed);
        }
        if (source.Style != null) {
            this.Style = new String(source.Style);
        }
        if (source.FaceStrictMode != null) {
            this.FaceStrictMode = new Boolean(source.FaceStrictMode);
        }
        if (source.SeamLess != null) {
            this.SeamLess = new Boolean(source.SeamLess);
        }
        if (source.TexRes != null) {
            this.TexRes = new String(source.TexRes);
        }
        if (source.TexFmt != null) {
            this.TexFmt = new String(source.TexFmt);
        }
        if (source.BakeLighting != null) {
            this.BakeLighting = new Boolean(source.BakeLighting);
        }
        if (source.AoStrength != null) {
            this.AoStrength = new Float(source.AoStrength);
        }
        if (source.AddRma != null) {
            this.AddRma = new Boolean(source.AddRma);
        }
        if (source.Footnote != null) {
            this.Footnote = new String(source.Footnote);
        }
        if (source.StoreCosParam != null) {
            this.StoreCosParam = new AigcStoreCosParam(source.StoreCosParam);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelVersion", this.ModelVersion);
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "ImageUrl", this.ImageUrl);
        this.setParamArrayObj(map, prefix + "MultiViewImages.", this.MultiViewImages);
        this.setParamSimple(map, prefix + "GenerateType", this.GenerateType);
        this.setParamSimple(map, prefix + "MeshUrl", this.MeshUrl);
        this.setParamSimple(map, prefix + "EnablePBR", this.EnablePBR);
        this.setParamSimple(map, prefix + "FaceCount", this.FaceCount);
        this.setParamSimple(map, prefix + "KeepUV", this.KeepUV);
        this.setParamSimple(map, prefix + "ResultFormat", this.ResultFormat);
        this.setParamSimple(map, prefix + "Seed", this.Seed);
        this.setParamSimple(map, prefix + "Style", this.Style);
        this.setParamSimple(map, prefix + "FaceStrictMode", this.FaceStrictMode);
        this.setParamSimple(map, prefix + "SeamLess", this.SeamLess);
        this.setParamSimple(map, prefix + "TexRes", this.TexRes);
        this.setParamSimple(map, prefix + "TexFmt", this.TexFmt);
        this.setParamSimple(map, prefix + "BakeLighting", this.BakeLighting);
        this.setParamSimple(map, prefix + "AoStrength", this.AoStrength);
        this.setParamSimple(map, prefix + "AddRma", this.AddRma);
        this.setParamSimple(map, prefix + "Footnote", this.Footnote);
        this.setParamObj(map, prefix + "StoreCosParam.", this.StoreCosParam);

    }
}

