from PIL import Image, ImageFilter, ImageEnhance

def grayscale(input_path, output_path, intensity):
    img = Image.open(input_path)
    enhancer = ImageEnhance.Color(img)
    img = enhancer.enhance(float(intensity))
    img.save(output_path)
    return output_path

def blur(input_path, output_path, intensity):
    img = Image.open(input_path)
    img = img.filter(ImageFilter.GaussianBlur(float(intensity)))
    img.save(output_path)
    return output_path

def sharpen(input_path, output_path, intensity):
    img = Image.open(input_path)
    enhancer = ImageEnhance.Sharpness(img)
    img = enhancer.enhance(float(intensity))
    img.save(output_path)
    return output_path

def brighten(input_path, output_path, intensity):
    img = Image.open(input_path)
    enhancer = ImageEnhance.Brightness(img)
    img = enhancer.enhance(float(intensity))
    img.save(output_path)
    return output_path

def rotate(input_path, output_path, angle):
    img = Image.open(input_path)
    img = img.rotate(float(angle), expand=True)
    img.save(output_path)
    return output_path
